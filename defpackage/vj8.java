package defpackage;

import one.me.members.list.MembersListWidget;

/* loaded from: classes2.dex */
public final /* synthetic */ class vj8 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MembersListWidget b;

    public /* synthetic */ vj8(MembersListWidget membersListWidget, int i) {
        this.a = i;
        this.b = membersListWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        MembersListWidget membersListWidget = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = MembersListWidget.H0;
                return xy6.n(membersListWidget.m0().getContext());
            case 1:
                k77[] k77VarArr2 = MembersListWidget.H0;
                s16 s16Var = membersListWidget.n0().o;
                return new uj8(membersListWidget.b, membersListWidget.c, new r7e(new vj8(membersListWidget, 2)), membersListWidget.o, new vj8(membersListWidget, 3), s16Var);
            case 2:
                k77[] k77VarArr3 = MembersListWidget.H0;
                ej8 ej8Var = ej8.a;
                r7e r7eVarD = ej8Var.getAccessor().d(pae.class);
                r7e r7eVarD2 = ej8Var.getAccessor().d(ap3.class);
                r7e r7eVarD3 = ej8Var.getAccessor().d(bv2.class);
                r7e r7eVarD4 = ej8Var.getAccessor().d(v86.class);
                r7e r7eVarD5 = ej8Var.getAccessor().d(gsc.class);
                r7e r7eVarD6 = ej8Var.getAccessor().d(f03.class);
                r7e r7eVarD7 = ej8Var.getAccessor().d(r59.class);
                aw2 aw2Var = (aw2) ((bv2) r7eVarD3.getValue());
                long j = membersListWidget.b;
                i22 i22Var = (i22) aw2Var.m(j).a.getValue();
                if (i22Var == null) {
                    udd.s(ek8.class.getName(), us8.j(j, "We're trying to create members loader for chat(#", ") without the chat in cache"), null);
                    return new bk8();
                }
                int iC = i22Var.b.c();
                ch2 ch2Var = membersListWidget.c;
                return (iC > 99 || i22Var.G()) ? new vk0(j, ch2Var, (pae) r7eVarD.getValue(), r7eVarD3, r7eVarD2, r7eVarD4, r7eVarD7) : new fkd(j, ch2Var, (f03) r7eVarD6.getValue(), r7eVarD3, r7eVarD2, r7eVarD5, (pae) r7eVarD.getValue(), r7eVarD7);
            default:
                k77[] k77VarArr4 = MembersListWidget.H0;
                return membersListWidget.n0().c;
        }
    }
}
