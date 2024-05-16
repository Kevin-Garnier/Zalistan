package fr.telecom.paris.pace.core.ui;

import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import fr.telecom.paris.pace.core.utils.RandomDateGenerator;

import java.util.*;

public class Model implements Json.Serializable {
    JsonValue story;

    private int year;

    private boolean game_over;

    private Event current_event;

    private ArrayList<Event> randoms;

    private HashSet<Integer> randoms_ids_done;

    private HashSet<Integer> major_events_done;

    private float stability;

    private float liberty;

    private float propaganda;

    private HashMap<Integer,String> dates;

    private RandomDateGenerator rdDate;

    public Model() {
        this.stability = -1;
        this.liberty = -1;
        this.year = -1;
        this.propaganda = -1;
        randoms = new ArrayList<>();
        randoms_ids_done = new HashSet<>();
        major_events_done = new HashSet<>();
        dates = new HashMap<>();
        rdDate = new RandomDateGenerator();
        game_over = false;
    }
    public void dispose() {
    }

    public void startGame() {
        if (year < 0) {
            year = 1988;
        }
        if (liberty < 0) {
            liberty = 0.5f;
        }

        if (stability < 0) {
            stability = 0.7f;
        }

        if (propaganda < 0) {
            propaganda = 0.7f;
        }
        load_story();
        nextYear();

    }

    public int getYear() {
        return year;
    }

    public String getYearString() {
        if (game_over)
            return "Fin";
        return Integer.toString(year);

    }

    public void nextYear() {
        year++;
        String event_name = dates.get(year);
        if (event_name != null) {
            loadEvent(event_name);
        } else {
            Random random = new Random();
            current_event = randoms.get(random.nextInt(randoms.size()));
        }
        stability += current_event.stability*2;
        liberty += current_event.liberty*2;
        propaganda += current_event.propaganda*2;
        notify_country_status();
        check_game_status();


    }

    private void check_game_status() {
        if (stability <= 0 || liberty >=1) {
            end_of_game();
            return;
        }
        if (liberty <= 0) {
            end_of_liberty();
        }
        if (propaganda <= 0) {
            end_of_propaganda();
        }

        if (propaganda >= 1 && liberty >= 0.7) {
            paradox();
        }
    }

    public void nextYear(EventChoices choice) {
        year++;
        loadEvent(choice.event_name);
        stability += current_event.stability;
        liberty += current_event.liberty;
        propaganda += current_event.propaganda;
        notify_country_status();
        check_game_status();
    }

    private void paradox() {
        current_event.content += "\n"+Assets.getInstance().getText("paradox");
        if (stability <= 0.3) {
            stability -= 0.5f;
            current_event.content += "\n"+Assets.getInstance().getText("stability_down");
        }
    }

    private void end_of_propaganda() {
        current_event.content += "\n"+Assets.getInstance().getText("end_of_propaganda");
        if (liberty <= 0.3) {
            stability -= 0.5f;
            current_event.content += "\n"+Assets.getInstance().getText("stability_down");
        }
    }

    private void end_of_liberty() {
        current_event.content += "\n"+Assets.getInstance().getText("end_of_liberty");
        if (propaganda <= 0.8) {
            stability -= 0.5f;
            current_event.content += "\n"+Assets.getInstance().getText("stability_down");
        }

    }

    private void end_of_game() {
        if (stability <= 0) {
            loadEvent("end_of_the_game_fall");
            game_over = true;
            return;
        }
        if (liberty >= 1) {
            loadEvent("end_of_the_game_liberty");
            game_over = true;
            return;
        }
    }

    public float getLiberty() {
        return liberty;
    }

    public float getPropaganda() {
        return propaganda;
    }

    public float getStability() {
        return stability;
    }

    private void notify_country_status() {
        if (stability >= 1) {
            current_event.content += "\n"+Assets.getInstance().getText("stability_max");
        }
        if (stability <= 0) {
            current_event.content += "\n"+Assets.getInstance().getText("stability_min");
        }
        if (liberty >= 1) {
            current_event.content += "\n"+Assets.getInstance().getText("liberty_max");
        }
        if (liberty <= 0) {
            current_event.content += "\n"+Assets.getInstance().getText("liberty_min");
        }
        if (propaganda >= 1) {
            current_event.content += "\n"+Assets.getInstance().getText("propaganda_max");
        }
        if (propaganda <= 0) {
            current_event.content += "\n"+Assets.getInstance().getText("propaganda_min");
        }
    }

    public String getSecretDocumentSubject() {
        return "Secret Document";
    }

    public String getSecretDocumentContent() {
        return "This is a secret document";
    }

    public void load_story() {
        // Load the story
        story = Assets.getInstance().getStory();
        for (JsonValue event : story.get("dates")) {
            dates.put(event.getInt("year"), event.getString("name"));
        }

    }

    public void loadEvent(String event) {
        JsonValue event_json = story.get(event);
        current_event = loadEvent(event_json);

        if (event_json.has("removes")) {
            for (JsonValue remove : event_json.get("removes")) {
                randoms_ids_done.remove(remove.getInt("id"));
                major_events_done.remove(remove.getInt("id"));
            }
            for (Event random : randoms) {
                if (!major_events_done.contains(random.need)) {
                    randoms_ids_done.remove(random.id);
                }
            }
        }
    }

    public Event loadEvent(JsonValue event) {
        String subject = event.getString("subject");
        String content = event.getString("text");
        float stability = 0;
        float liberty = 0;
        float propaganda = 0;
        ArrayList<EventChoices> choices = new ArrayList<>();
        int id = event.getInt("id");
        String next = null;
        if (event.has("next")) {
            next = event.getString("next");
        }
        int need = -1;
        if (event.has("need")) {
            need = event.getInt("need");
        }
        char type = event.getChar("type");
        switch (type) {
            case 'm':
                major_events_done.add(event.getInt("id"));
                dates.remove(year);
                break;
            case 'r':
                randoms_ids_done.add(event.getInt("id"));
                break;
            default:
                break;
        }
        if (event.has("choices")) {
            for (JsonValue choice : event.get("choices")) {
                choices.add(new EventChoices(choice.getString("text"), choice.getString("next", "")));
            }
        }
        if (event.has("stability")) {
            stability += event.getFloat("stability");
        }
        if(event.has("liberty")) {
            liberty += event.getFloat("liberty");
        }
        if (event.has("propaganda")) {
            propaganda += event.getFloat("propaganda");
        }
        if (event.has("randoms")) {
            for (JsonValue random : event.get("randoms")) {
                JsonValue random_event = story.get(random.toString());
                randoms.add(loadEvent(random_event));
            }
        }
        return new Event(id, need, subject, content, stability, liberty, propaganda, next, choices, type);
    }

    public String getContent() {
        return current_event.getContent();
    }

    public String getDate() {
        return rdDate.DateToString(rdDate.nextDate(year,year));

    }

    public ArrayList<EventChoices> getChoices() {
        return current_event.choices;
    }

    public String getSubject() {
        return current_event.getSubject();
    }

    public Event getCurrentEvent() {
        return current_event;
    }

    public void loadNewEvent() {
        String event_name = dates.get(year);
        if (event_name != null) {
            loadEvent(event_name);
        } else {
            Random random = new Random();
            current_event = randoms.get(random.nextInt(randoms.size()));
        }
        stability += current_event.stability;
        liberty += current_event.liberty;
        propaganda += current_event.propaganda;
        notify_country_status();
        if (stability <= 0 || liberty >=1) {
            end_of_game();
        }
        if (liberty <= 0) {
            end_of_liberty();
        }
        if (propaganda <= 0) {
            end_of_propaganda();
        }

        if (propaganda >= 1 && liberty >= 0.7) {
            paradox();
        }
    }

    public float getOldStability() {
        return stability - current_event.stability;
    }

    public float getOldLiberty() {
        return liberty - current_event.liberty;
    }

    public float getOldPropaganda() {
        return propaganda - current_event.propaganda;
    }

    public boolean isGameOver() {
        return game_over;
    }

    @Override
    public void write(Json json) {
        json.writeValue("year", year);
        json.writeValue("stability", stability);
        json.writeValue("liberty", liberty);
        json.writeValue("propaganda", propaganda);
        json.writeValue("current_event", current_event);
        json.writeValue("randoms", randoms);
        json.writeValue("randoms_ids_done", randoms_ids_done);
    }

    @Override
    public void read(Json json, JsonValue jsonData) {
        year = jsonData.getInt("year");
        stability = jsonData.getFloat("stability");
        liberty = jsonData.getFloat("liberty");
        propaganda = jsonData.getFloat("propaganda");
        current_event = json.readValue(Event.class, jsonData.get("current_event"));
        randoms = json.readValue(ArrayList.class, jsonData.get("randoms"));
        randoms_ids_done = json.readValue(HashSet.class, jsonData.get("randoms_ids_done"));
        dates = new HashMap<>();
        load_story();
    }

    public static class Event {
        private final String subject;
        private String content;

        private final float stability;

        private final float liberty;

        private final float propaganda;

        private final int id;

        private final int need;
        private final String next;

        private ArrayList<EventChoices> choices;

        private final EventTypes type;

        public Event() {
            this.subject = "";
            this.content = "";
            this.stability = 0;
            this.liberty = 0;
            this.propaganda = 0;
            this.id = 0;
            this.need = 0;
            this.next = "";
            this.choices = new ArrayList<>();
            this.type = EventTypes.MAJOR;
        }

        public Event(int id, int need, String subject, String content, float stability, float liberty, float propaganda, String next, ArrayList<EventChoices> choices, char type) {
            this.subject = subject;
            this.content = content + "\n";
            this.stability = stability;
            this.liberty = liberty;
            this.propaganda = propaganda;
            this.id = id;
            this.need = need;
            this.next = next;
            this.choices = choices;
            this.type = compute_type(type);
            notify_modifications();
        }

        private void notify_modifications() {
            if (stability > 0) {
                this.content += "\n" + Assets.getInstance().getText("stability_up");
            } else if (stability < 0) {
                this.content += "\n" + Assets.getInstance().getText("stability_down");
            }
            if (liberty > 0) {
                this.content += "\n" + Assets.getInstance().getText("liberty_up");
            } else if (liberty < 0) {
                this.content += "\n" + Assets.getInstance().getText("liberty_down");
            }
            if (propaganda > 0) {
                this.content += "\n" + Assets.getInstance().getText("propaganda_up");
            } else if (propaganda < 0) {
                this.content += "\n" + Assets.getInstance().getText("propaganda_down");
            }
        }

        public String getContent() {
            return content;
        }

        public String getSubject() {
            return subject;
        }

        public EventTypes getType() {
            return type;
        }

        private EventTypes compute_type(char type) {
            switch (type) {
                case 'm':
                    return EventTypes.MAJOR;

                case 'r':
                    return EventTypes.RANDOM;

                case 's':
                    return EventTypes.SPECIAL;

                case 'a':
                    return EventTypes.ANSWER;
                case 'i':
                    return EventTypes.INTRODUCTION;
                case 'e':
                    return EventTypes.END;
                default:
                    return null;
            }


        }

        public boolean hasChoices() {
            return !choices.isEmpty();
        }
    }

    public static class EventChoices {
        private final String text;
        private final String event_name;

        private EventChoices() {
            this.text = "";
            this.event_name = "";
        }

        private EventChoices(String text, String event_name) {
            this.text = text;
            this.event_name = event_name;
        }

        public String getText() {
            return text;
        }
    }

    public enum EventTypes {
        MAJOR,
        RANDOM,
        SPECIAL,
        ANSWER,
        END,
        INTRODUCTION
    }
}
