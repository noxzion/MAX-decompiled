package defpackage;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class pxc extends l5e implements i26 {
    public final /* synthetic */ Long A0;
    public final /* synthetic */ jv5 B0;
    public Object X;
    public int Y;
    public final /* synthetic */ List Z;
    public final /* synthetic */ boolean w0;
    public final /* synthetic */ CharSequence x0;
    public final /* synthetic */ qxc y0;
    public final /* synthetic */ long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pxc(List list, boolean z, CharSequence charSequence, qxc qxcVar, long j, Long l, jv5 jv5Var, Continuation continuation) {
        super(2, continuation);
        this.Z = list;
        this.w0 = z;
        this.x0 = charSequence;
        this.y0 = qxcVar;
        this.z0 = j;
        this.A0 = l;
        this.B0 = jv5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pxc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pxc(this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, this.B0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v44, types: [java.util.Queue] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        k2b k2bVar;
        Object objA;
        LinkedList linkedList;
        pu3 pu3Var;
        int iO;
        String string;
        Object objB;
        int i = 2;
        pu3 pu3Var2 = pu3.a;
        int i2 = this.Y;
        CharSequence charSequence = this.x0;
        long j = this.z0;
        qxc qxcVar = this.y0;
        if (i2 == 0) {
            wx3.H(obj);
            List list = this.Z;
            udd.H("SendMessageWithMediaUseCase", "Sending messages with media. Media count " + list.size(), null);
            k2bVar = new k2b(list, !this.w0 && list.size() > 1, charSequence);
            gw8 gw8Var = (gw8) qxcVar.e.getValue();
            this.X = k2bVar;
            this.Y = 1;
            objA = gw8Var.a(j, this.A0, this);
            if (objA == pu3Var2) {
                return pu3Var2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r0 = (Queue) this.X;
                wx3.H(obj);
                linkedList = r0;
                objB = obj;
                linkedList.addAll((List) objB);
                ((luf) qxcVar.b.getValue()).a(new g1d(new g0d(j, linkedList, i)));
                return jue.a;
            }
            k2b k2bVar2 = (k2b) this.X;
            wx3.H(obj);
            k2bVar = k2bVar2;
            objA = obj;
        }
        sq8 sq8Var = (sq8) objA;
        List listB = ((m86) qxcVar.f.getValue()).b(charSequence, j);
        linkedList = new LinkedList();
        th8 th8Var = (th8) qxcVar.c.getValue();
        th8Var.getClass();
        if (k2bVar.b) {
            vqc vqcVar = (vqc) th8Var.a;
            vqcVar.getClass();
            pu3Var = pu3Var2;
            iO = (int) vqcVar.o(PmsKey.f57maxattachcount, 12);
        } else {
            pu3Var = pu3Var2;
            iO = 1;
        }
        List list2 = k2bVar.a;
        int size = list2 != null ? list2.size() : 0;
        if (size == 0 && !r1g.p(k2bVar.c)) {
            udd.s("SendMessageWithMediaUseCase", "Unexpected empty media list", null);
        } else if (size > 0) {
            int i3 = 0;
            boolean z = false;
            while (i3 < size) {
                int i4 = i3 + iO;
                try {
                    c1d c1dVar = new c1d(j, new ArrayList(list2.subList(i3, Math.min(size, i4))));
                    if (!z) {
                        if (charSequence != null) {
                            try {
                                string = charSequence.toString();
                            } catch (Throwable th) {
                                th = th;
                                z = true;
                                udd.s("th8", "splitMedias: Exception after split medias for send", th);
                                i3 = i4;
                            }
                        } else {
                            string = null;
                        }
                        c1dVar.m = string;
                        c1dVar.n = listB;
                        c1dVar.b = sq8Var;
                        z = true;
                    }
                    linkedList.add(new d1d(c1dVar));
                } catch (Throwable th2) {
                    th = th2;
                }
                i3 = i4;
            }
        }
        g86 g86Var = (g86) qxcVar.d.getValue();
        this.X = linkedList;
        i = 2;
        this.Y = 2;
        objB = g86Var.b(this.B0, this);
        pu3 pu3Var3 = pu3Var;
        if (objB == pu3Var3) {
            return pu3Var3;
        }
        linkedList.addAll((List) objB);
        ((luf) qxcVar.b.getValue()).a(new g1d(new g0d(j, linkedList, i)));
        return jue.a;
    }
}
