package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.profile.screens.members.ChatMembersScreen;

/* loaded from: classes2.dex */
public final class ph2 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ph2(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        boolean z = false;
        switch (this.a) {
            case 0:
                if (((Number) obj).intValue() == 10101 && (!((Set) this.b).isEmpty())) {
                    k77[] k77VarArr = ChatMembersScreen.y0;
                    ChatMembersScreen chatMembersScreen = (ChatMembersScreen) this.c;
                    Set set = (Set) chatMembersScreen.n0().w0.a.getValue();
                    if (set == null) {
                        set = qw4.a;
                    }
                    di2 di2VarM0 = chatMembersScreen.m0();
                    taf.n(di2VarM0, ((n3a) ((pae) di2VarM0.Y.getValue())).b(), null, new ai2(set, di2VarM0, null), 2);
                }
                return jue.a;
            case 1:
                lk3 lk3Var = (lk3) obj;
                if (((fu2) this.b).S0.d(lk3Var.a) || lk3Var.z0) {
                    z = true;
                } else {
                    List list = lk3Var.o;
                    if (list != null) {
                        Long l = (Long) this.c;
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                long jLongValue = ((Number) it.next()).longValue();
                                if (l != null && jLongValue == l.longValue()) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                ((ed3) this.b).e((mo1) this.c);
                return jue.a;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ((AtomicBoolean) this.b).set(zBooleanValue);
                ((j2b) ((g2b) ((t97) this.c).getValue())).a.i("app.debug.fresco", zBooleanValue);
                m75.a.j(zBooleanValue ? 2 : 6);
                return jue.a;
            default:
                lk3 lk3Var2 = (lk3) obj;
                if (((ksa) this.b).J0.d(lk3Var2.a) || lk3Var2.z0) {
                    z = true;
                } else {
                    List list2 = lk3Var2.o;
                    if (list2 != null) {
                        Long l2 = (Long) this.c;
                        if (!list2.isEmpty()) {
                            Iterator it2 = list2.iterator();
                            while (it2.hasNext()) {
                                long jLongValue2 = ((Number) it2.next()).longValue();
                                if (l2 != null && jLongValue2 == l2.longValue()) {
                                    z = true;
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}
