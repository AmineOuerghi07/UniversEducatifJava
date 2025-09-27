package tn.esprit.src.utils;

import tn.esprit.src.Application;
import tn.esprit.src.entities.User;

import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

public class UserUtils {
    private static final String USER_PREFERENCES_NODE = "user_preferences";
    public static User ConnectedUser;
    public User getConnectedUser() {
        Preferences preferences = Preferences.userNodeForPackage(Application.class);
        User user = new User(preferences.getInt("idConnectedUser", -1),
                preferences.get("UsernameConnectedUser", "username not found"),
                preferences.get("passwordConnectedUser", ""),
                preferences.get("StatusConnectedUser", "Status Not found"),
                preferences.get("emailConnectedUser", "Email@noFound.com"));

        return user;

    }

    public void saveObjectToPreferences(Preferences preferences, User user) {
        preferences.putInt("idConnectedUser", user.getIdUser());
        preferences.put("emailConnectedUser", user.getEmail());
        preferences.put("passwordConnectedUser", user.getPassword());
        preferences.put("StatusConnectedUser", user.getStatus());
        preferences.put("UsernameConnectedUser", user.getUserName());
    }

    public User clearUser() throws BackingStoreException {
        Preferences preferences = Preferences.userNodeForPackage(Application.class);
        // preferences.clear();

        // Create and return a User object with default values
        User user = new User(-1, "username not found", "", "Status Not found", "Email@noFound.com");
        preferences.putInt("idConnectedUser", user.getIdUser());
        preferences.put("emailConnectedUser", user.getEmail());
        preferences.put("passwordConnectedUser", user.getPassword());
        preferences.put("StatusConnectedUser", user.getStatus());
        preferences.put("UsernameConnectedUser", user.getUserName());
        return user;
    }
}
