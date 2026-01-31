package phonebook;

import java.util.*;

public class DataStructures {
    public static Stack<Contact> recentlyAdded = new Stack<>();
    public static Queue<Contact> contactQueue = new LinkedList<>();
    public static List<Contact> contactList = new LinkedList<>();
    public static Map<String, Contact> contactMap = new TreeMap<>();

    public static void addContact(Contact c) {
        contactList.add(c);
        contactQueue.add(c);
        contactMap.put(c.getName().toLowerCase(), c);
        recentlyAdded.push(c);
    }

    public static Contact search(String key) {
        return contactMap.getOrDefault(key.toLowerCase(), null);
    }

    public static boolean delete(String name) {
        Contact removed = contactMap.remove(name.toLowerCase());
        if (removed != null) {
            contactList.remove(removed);
            contactQueue.remove(removed);
            return true;
        }
        return false;
    }

    public static List<Contact> getAllContacts() {
        return new ArrayList<>(contactMap.values());
    }

    public static Stack<Contact> getRecentlyAddedContacts() {
        return recentlyAdded;
    }
}
