package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class ns7 implements i13, i83, goe, x89, j26, vu9, gw3, tyd, Provider {
    public static Context o;
    public final /* synthetic */ int a;
    public static final ns7 b = new ns7(1);
    public static final ns7 c = new ns7(2);
    public static final ns7 X = new ns7(3);
    public static final ns7 Y = new ns7(4);
    public static final ns7 Z = new ns7(5);

    public /* synthetic */ ns7(int i) {
        this.a = i;
    }

    public static m68 c(int i) {
        Object next;
        pz4 pz4Var = m68.Z;
        pz4Var.getClass();
        u1 u1Var = new u1(0, pz4Var);
        while (true) {
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (((m68) next).ordinal() == i) {
                break;
            }
        }
        m68 m68Var = (m68) next;
        return m68Var == null ? m68.b : m68Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(long r8, int r10, defpackage.et0 r11, defpackage.jv5 r12, boolean r13, kotlin.coroutines.Continuation r14) {
        /*
            r7 = this;
            boolean r0 = r14 instanceof defpackage.xl2
            if (r0 == 0) goto L14
            r0 = r14
            xl2 r0 = (defpackage.xl2) r0
            int r1 = r0.w0
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.w0 = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            xl2 r0 = new xl2
            r0.<init>(r7, r14)
            goto L12
        L1a:
            java.lang.Object r7 = r6.Y
            pu3 r14 = defpackage.pu3.a
            int r0 = r6.w0
            r1 = 1
            if (r0 == 0) goto L35
            if (r0 != r1) goto L2d
            int r10 = r6.X
            boolean r13 = r6.o
            defpackage.wx3.H(r7)
            goto L63
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            defpackage.wx3.H(r7)
            r7 = 0
            if (r12 == 0) goto L3f
            java.util.Set r0 = r12.a
            r2 = r0
            goto L40
        L3f:
            r2 = r7
        L40:
            if (r12 == 0) goto L46
            java.lang.Long r0 = r12.b
            r3 = r0
            goto L47
        L46:
            r3 = r7
        L47:
            if (r12 == 0) goto L4b
            java.lang.CharSequence r7 = r12.d
        L4b:
            r4 = r7
            java.lang.Long r7 = new java.lang.Long
            r7.<init>(r8)
            java.util.Set r5 = java.util.Collections.singleton(r7)
            r6.o = r13
            r6.X = r10
            r6.w0 = r1
            r1 = r11
            java.lang.Object r7 = r1.a(r2, r3, r4, r5, r6)
            if (r7 != r14) goto L63
            return r14
        L63:
            gv5 r7 = (defpackage.gv5) r7
            yl2 r8 = new yl2
            r8.<init>(r10, r7, r13)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns7.a(long, int, et0, jv5, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        return obj;
    }

    @Override // defpackage.vu9
    public yu9 call() {
        return new cv9(16);
    }

    @Override // defpackage.x89
    public Object f(ws8 ws8Var) {
        long J = 0;
        try {
            J = jjd.J(ws8Var, 0L);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
        }
        return Long.valueOf(J);
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new eye(0);
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(eo0.class, Executor.class)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x016b, code lost:
    
        if (r9 != 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x016d, code lost:
    
        r9 = 5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.util.Set] */
    @Override // defpackage.i13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.lbe q(defpackage.ws8 r23) {
        /*
            Method dump skipped, instructions count: 932
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ns7.q(ws8):lbe");
    }

    public String toString() {
        switch (this.a) {
            case 11:
                return "IdentityFunction";
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            default:
                return super.toString();
            case 13:
                return "MediaItemType";
        }
    }

    public ns7(HashMap map) {
        this.a = 10;
        map.size();
    }

    public ns7(ru1 ru1Var) {
        this.a = 9;
    }

    public ns7() {
        this.a = 7;
        new LinkedHashSet(20);
    }
}
