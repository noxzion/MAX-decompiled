package defpackage;

import android.os.Bundle;
import one.me.dialogs.share.media.ChatMediaDownloadBottomSheet;

/* loaded from: classes.dex */
public final class qbd extends qid {
    public static final qbd b = new qbd();

    @Override // defpackage.qid
    public final h34 c() {
        h34 h34Var = h34.c;
        return h34.c;
    }

    @Override // defpackage.qid
    public final i34 d(Bundle bundle) {
        final long jE0 = x87.E0("msg_id", bundle);
        final long jE02 = x87.E0("attach_id", bundle);
        final String strG0 = x87.G0("local_attach_id", bundle);
        final int iD0 = x87.D0("cause_ordinal", bundle);
        String string = bundle.getString("snack_bot_margin");
        final Integer numValueOf = string != null ? Integer.valueOf(Integer.parseInt(string)) : null;
        final Boolean boolS0 = x87.s0("force_dark", bundle);
        return new i34() { // from class: pbd
            @Override // defpackage.i34
            public final Object a() {
                return new ChatMediaDownloadBottomSheet(jE0, jE02, strG0, iD0, numValueOf, boolS0);
            }
        };
    }

    @Override // defpackage.qid
    public final void e(pid pidVar) {
        g34.a(pidVar, ":dialogs/share-media", new String[]{"msg_id", "attach_id", "local_attach_id", "cause_ordinal"}, null, 0, 14);
    }
}
