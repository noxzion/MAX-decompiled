package defpackage;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import one.me.members.list.MembersListWidget;
import one.me.profile.screens.addadmins.fromcontacts.AdminsFromContactsScreen;

/* loaded from: classes2.dex */
public final class i9 extends lx3 {
    public final long A0;
    public final String B0;
    public final List C0;

    public i9(long j, String str, List list, rr3 rr3Var) {
        super(rr3Var, 1);
        this.A0 = j;
        this.B0 = str;
        this.C0 = list;
    }

    @Override // defpackage.lx3
    public final void E(sgc sgcVar, int i) {
        rr3 membersListWidget;
        if (sgcVar.n()) {
            return;
        }
        int iT = hr1.t(((k9) this.C0.get(i)).c);
        String str = this.B0;
        if (iT == 0) {
            membersListWidget = new MembersListWidget(str, new aj8(this.A0, ch2.MEMBER, (Integer) null, 12), null);
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            membersListWidget = new AdminsFromContactsScreen(str, this.A0, null);
        }
        rr3 rr3Var = membersListWidget;
        rr3Var.setRetainViewMode(qr3.b);
        sgcVar.R(new vgc(rr3Var, null, null, null, false, -1));
    }

    @Override // defpackage.f6c
    public final int j() {
        return this.C0.size();
    }
}
