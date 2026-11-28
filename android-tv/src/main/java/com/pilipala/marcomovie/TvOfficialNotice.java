package com.pilipala.marcomovie;

import android.content.Context;
import android.widget.LinearLayout;

/**
 * Compatibility stub. Author-contact, feedback, official-community and donation modules
 * were removed by a downstream repackaging request. All entry points are inert so any
 * stale call site cannot show a dialog or expose related content.
 */
final class TvOfficialNotice {
    private TvOfficialNotice() {}

    static boolean shouldShowOnLaunch(Context context) {
        return false;
    }

    static void markSeen(Context context) {}

    static AppDialog showFirstLaunchDialog(final MainActivity a) {
        return null;
    }

    static AppDialog showContactAndGroupDialog(final MainActivity a) {
        return null;
    }

    static AppDialog showDonateDialog(final MainActivity a) {
        return null;
    }

    static LinearLayout buildInlineDonateCard(final MainActivity a, String cardTag, String qrTag) {
        return null;
    }
}
