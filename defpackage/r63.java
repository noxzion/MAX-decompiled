package defpackage;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class r63 extends qid {
    public static final r63 b = new r63();

    @Override // defpackage.qid
    public final h34 c() {
        return new h34(new hk2(17), new hk2(18));
    }

    @Override // defpackage.qid
    public final i34 d(Bundle bundle) {
        return new q63(x87.E0("chat_id", bundle), 0);
    }

    @Override // defpackage.qid
    public final void e(pid pidVar) {
        g34.a(pidVar, ":complaint", new String[]{"chat_id"}, null, 0, 14);
    }
}
