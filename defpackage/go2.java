package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class go2 {
    public final nj4 a;
    public final nj4 b;
    public final nj4 c;
    public final nj4 d;
    public final nj4 e;
    public final nj4 f;
    public final nj4 g;

    public go2(nj4 nj4Var, nj4 nj4Var2, nj4 nj4Var3, nj4 nj4Var4, nj4 nj4Var5, nj4 nj4Var6, nj4 nj4Var7) {
        this.a = nj4Var;
        this.b = nj4Var2;
        this.c = nj4Var3;
        this.d = nj4Var4;
        this.e = nj4Var5;
        this.f = nj4Var6;
        this.g = nj4Var7;
    }

    public final CharSequence a(i22 i22Var) {
        o62 o62Var;
        j62 j62Var;
        String string;
        tf3 tf3Var;
        List listEmptyList;
        if (i22Var.c0()) {
            return ((w6a) this.b.get()).a.getString(cic.K2);
        }
        ArrayList arrayListI = i22Var.i();
        if (i22Var.J()) {
            if (arrayListI.isEmpty()) {
                return null;
            }
            return ((q2b) this.d.get()).b((tf3) arrayListI.get(0));
        }
        if (i22Var.H()) {
            if (arrayListI.isEmpty()) {
                if (i22Var.b.c() == 0) {
                    return "";
                }
                if (i22Var.b0() && i22Var.b.c() == 1) {
                    return ((w6a) this.b.get()).a.getString(avb.tt_chat_participants_empty__subtitle);
                }
                return dhe.s(fsb.tt_chat_subtitle_count, i22Var.b.c(), ((w6a) this.b.get()).a);
            }
            int iC = i22Var.b.c();
            if (((ad3) this.a.get()).e() && i22Var.b0() && i22Var.b.e.size() >= i22Var.b.c()) {
                ArrayList arrayListI2 = i22Var.i();
                o2b o2bVar = (o2b) this.c.get();
                if (arrayListI2.isEmpty()) {
                    listEmptyList = Collections.emptyList();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = arrayListI2.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        try {
                            if (o2bVar.e(((tf3) next).n())) {
                                arrayList.add(next);
                            }
                        } catch (Throwable th) {
                            throw new RuntimeException(th);
                        }
                    }
                    listEmptyList = arrayList;
                }
                int size = listEmptyList.size();
                w6a w6aVar = (w6a) this.b.get();
                w6aVar.getClass();
                StringBuilder sb = new StringBuilder();
                sb.append(size + 1);
                sb.append(" ");
                int i = avb.tt_of;
                Context context = w6aVar.a;
                sb.append(context.getString(i));
                sb.append(" ");
                sb.append(iC);
                sb.append(" ");
                sb.append(context.getString(avb.tt_contact_status_online));
                string = sb.toString();
            } else {
                string = dhe.s(fsb.tt_chat_subtitle_count, iC, ((w6a) this.b.get()).a);
            }
        } else if (i22Var.G()) {
            w6a w6aVar2 = (w6a) this.b.get();
            int iC2 = i22Var.b.c();
            if (iC2 == 0) {
                w6aVar2.getClass();
                string = "";
            } else {
                string = dhe.s(fsb.tt_channel_subtitle_count, iC2, w6aVar2.a);
            }
        } else {
            if (i22Var.D()) {
                j62 j62Var2 = i22Var.b.K;
                if (!j62Var2.g) {
                    if (r1g.p(j62Var2.e)) {
                        return null;
                    }
                    return String.format(((w6a) this.b.get()).a.getString(avb.tt_chat_admin_group_name_subtitle), i22Var.b.K.e);
                }
                synchronized (i22Var.Z) {
                    try {
                        tf3Var = (!i22Var.D() || i22Var.Z.isEmpty()) ? null : (tf3) i22Var.Z.get(0);
                    } finally {
                    }
                }
                if (tf3Var != null) {
                    return tf3Var.d();
                }
                return null;
            }
            if (!i22Var.N() || (o62Var = i22Var.b) == null || (j62Var = o62Var.K) == null) {
                return null;
            }
            if (!j62Var.g) {
                w6a w6aVar3 = (w6a) this.b.get();
                w6aVar3.getClass();
                boolean zIsEmpty = TextUtils.isEmpty(null);
                Context context2 = w6aVar3.a;
                string = !zIsEmpty ? String.format(context2.getString(avb.tt_chat_group_name_subtitle), null) : context2.getString(avb.tt_chat_group_subtitle);
            } else {
                if (r1g.p(j62Var.e)) {
                    return null;
                }
                w6a w6aVar4 = (w6a) this.b.get();
                String str = i22Var.b.K.e;
                w6aVar4.getClass();
                boolean zIsEmpty2 = TextUtils.isEmpty(str);
                Context context3 = w6aVar4.a;
                string = !zIsEmpty2 ? String.format(context3.getString(avb.tt_chat_group_name_subtitle), str) : context3.getString(avb.tt_chat_group_subtitle);
            }
        }
        return string;
    }
}
