package persistence;

import org.json.JSONObject;

/*
 * This interface takes reference from Writable.java in JsonSerializationDemo.
 */
public interface Writable {
    JSONObject toJson();
}
