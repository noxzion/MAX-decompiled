package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final class io7 extends ibe {
    public io7(String str, boolean z, long j, long j2, long j3, String str2, long j4, long j5, long j6) {
        long j7;
        super(dfa.z0);
        s(ApiProtocol.KEY_TOKEN, str);
        d("interactive", z);
        if (j > 0) {
            n(j, "chatsSync");
            j7 = 0;
        } else {
            j7 = 0;
        }
        if (j2 > j7) {
            n(j2, "contactsSync");
        }
        if (j3 != j7) {
            n(j3, "presenceSync");
        }
        if (str2 != null && str2.length() != 0) {
            s("configHash", str2);
        }
        if (j4 > 0) {
            n(j4, "callsSync");
        }
        if (j5 > 0) {
            n(j5, "lastLogin");
        }
        if (j6 > 0) {
            n(j6, "draftsSync");
        }
    }

    @Override // defpackage.ibe
    public final jbe P() {
        return cqc.X;
    }

    @Override // defpackage.ibe
    public final boolean V() {
        return false;
    }
}
