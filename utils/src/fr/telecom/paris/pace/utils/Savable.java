
package fr.telecom.paris.pace.utils;

public interface Savable {

	void load (DbObject from);

	DbObject toDBO ();

}
