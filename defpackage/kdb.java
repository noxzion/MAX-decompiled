package defpackage;

import android.app.Activity;

/* loaded from: classes2.dex */
public final class kdb extends u2 {
    public static final kdb c = new kdb(8);

    public static a34 b2(long j, long j2) {
        return new a34(wn6.k(hr1.k(j, ":profile/edit/admin_permission?chat_id=", "&contact_id="), j2, "&permissions_type=change_admin"));
    }

    public final void Z1(long j) {
        P1().b(":profile/add-members?chat_id=" + j, null);
    }

    public final void a2(long j) {
        P1().b(us8.j(j, ":chats?id=", "&type=local"), null);
    }

    public final void c2(long j) {
        P1().b(":profile/invite?id=" + j, null);
    }

    public final void d2(long j, String str) {
        P1().b(":profile/members?id=" + j + "&type=" + str, null);
    }

    public final void e2(long j) {
        d34 d34VarP1 = P1();
        mn mnVar = new mn(12);
        mnVar.b = ":profile";
        mnVar.T(Long.valueOf(j), "id");
        mnVar.T("contact", "type");
        d34VarP1.c(mnVar.u(), null);
    }

    public final void f2() {
        Activity activityD;
        if (P1().d() || (activityD = ((y3a) P1().a()).f().C().d()) == null) {
            return;
        }
        activityD.finish();
    }
}
