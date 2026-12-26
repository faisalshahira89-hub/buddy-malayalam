package app.buddy.assistant;

import android.app.Application;
import android.content.Context;

/** The app's context, for code with no Context at hand (static helpers) that needs a string in the user's language. */
public class BuddyApp extends Application {
    private static Context ctx;

    @Override
    public void onCreate() {
        super.onCreate();
        ctx = this;
        try {
            android.content.SharedPreferences sp = getSharedPreferences("buddy", MODE_PRIVATE);
            if (!sp.getBoolean("ui_en_default_v2", false)) {
                boolean wasAutoMl = sp.getBoolean("ml_locale_init", false);
                sp.edit().putBoolean("ui_en_default_v2", true).apply();
                if (android.os.Build.VERSION.SDK_INT >= 33) {
                    android.app.LocaleManager lm = getSystemService(android.app.LocaleManager.class);
                    if (lm != null) {
                        android.os.LocaleList cur = lm.getApplicationLocales();
                        if (cur.isEmpty() || (wasAutoMl && "ml".equals(cur.toLanguageTags()))) {
                            lm.setApplicationLocales(android.os.LocaleList.forLanguageTags("en"));
                        }
                    }
                }
            }
        } catch (Exception ignored) {
        }
        Edition.onAppCreate(this); // what starts with the process: each app has its own
    }

    static Context context() {
        return ctx;
    }

    /** String resource id in the app's language, formatted with args if there are any. */
    static String str(int id, Object... args) {
        return args.length == 0 ? ctx.getString(id) : ctx.getString(id, args);
    }

    /** Plural resource id for the count n, formatted with args (usually n itself). */
    static String plural(int id, int n, Object... args) {
        return ctx.getResources().getQuantityString(id, n, args);
    }
}
