package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wo3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ xo3 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo3(xo3 xo3Var, Continuation continuation) {
        super(2, continuation);
        this.Y = xo3Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wo3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wo3(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List list;
        lk3 lk3Var;
        Object next;
        lk3 lk3Var2;
        Object obj2;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        int i2 = 1;
        if (i == 0) {
            wx3.H(obj);
            xo3 xo3Var = this.Y;
            List listS0 = o23.s0((Set) ((AtomicReference) xo3Var.a.X).get());
            bk3 bk3Var = (bk3) ((ok3) xo3Var.b.getValue()).a().getValue();
            if (bk3Var.b()) {
                return jueVar;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = listS0.size();
            int i3 = 0;
            while (i3 < size) {
                zta ztaVar = (zta) listS0.get(i3);
                int i4 = vo3.$EnumSwitchMapping$0[ztaVar.b.ordinal()];
                long j = ztaVar.a;
                if (i4 == i2) {
                    list = listS0;
                    List list2 = bk3Var.c;
                    if (list2 != null) {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (((lk3) next).a == j) {
                                break;
                            }
                        }
                        lk3Var = (lk3) next;
                    } else {
                        lk3Var = null;
                    }
                    if (lk3Var != null) {
                        String string = lk3Var.b.toString();
                        Uri uri = lk3Var.Z;
                        arrayList2.add(new goa(lk3Var.a, string, uri != null ? uri.toString() : null));
                    }
                } else if (i4 != 2) {
                    list = listS0;
                } else {
                    List list3 = bk3Var.a;
                    if (list3 != null) {
                        Iterator it2 = list3.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                list = listS0;
                                obj2 = null;
                                break;
                            }
                            Object next2 = it2.next();
                            list = listS0;
                            if (((lk3) next2).a == j) {
                                obj2 = next2;
                                break;
                            }
                            listS0 = list;
                        }
                        lk3Var2 = (lk3) obj2;
                    } else {
                        list = listS0;
                        lk3Var2 = null;
                    }
                    if (lk3Var2 != null) {
                        arrayList.add(Long.valueOf(lk3Var2.a));
                    }
                }
                i3++;
                listS0 = list;
                i2 = 1;
            }
            mm3 mm3Var = new mm3(arrayList, arrayList2);
            hcd hcdVar = xo3Var.f;
            ro3 ro3Var = new ro3(mm3Var);
            this.X = 1;
            if (hcdVar.a(ro3Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
