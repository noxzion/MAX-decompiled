package defpackage;

import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jd1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ td1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jd1(td1 td1Var, Continuation continuation) {
        super(2, continuation);
        this.Y = td1Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        jd1 jd1Var = (jd1) n((Map) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        jd1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        jd1 jd1Var = new jd1(this.Y, continuation);
        jd1Var.X = obj;
        return jd1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0096, code lost:
    
        r3 = defpackage.hwf.a(r3);
     */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r11) {
        /*
            r10 = this;
            defpackage.wx3.H(r11)
            java.lang.Object r11 = r10.X
            java.util.Map r11 = (java.util.Map) r11
            td1 r10 = r10.Y
            grd r0 = r10.E0
        Lb:
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            qa r2 = (defpackage.qa) r2
            boolean r3 = r11.isEmpty()
            if (r3 == 0) goto L20
            int r3 = defpackage.r1a.S1
            hge r4 = new hge
            r4.<init>(r3)
            goto L2c
        L20:
            int r3 = defpackage.q1a.a
            int r4 = r11.size()
            dge r5 = new dge
            r5.<init>(r3, r4)
            r4 = r5
        L2c:
            m54 r3 = r10.Y
            r3.getClass()
            int r3 = r11.size()
            r5 = 5
            if (r3 > r5) goto L3d
            java.util.ArrayList r3 = defpackage.m54.g(r11)
            goto L9a
        L3d:
            lg7 r3 = defpackage.hwf.c()
            java.util.Set r6 = r11.entrySet()
            java.util.Iterator r6 = r6.iterator()
            r7 = 0
        L4a:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L96
            java.lang.Object r8 = r6.next()
            int r9 = r7 + 1
            if (r7 < 0) goto L91
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8
            if (r7 >= r5) goto L71
            java.lang.Object r7 = r8.getKey()
            le1 r7 = (defpackage.le1) r7
            java.lang.Object r8 = r8.getValue()
            vl1 r8 = (defpackage.vl1) r8
            aze r7 = defpackage.m54.j(r7, r8)
            r3.add(r7)
            r7 = r9
            goto L4a
        L71:
            bze r5 = new bze
            int r6 = defpackage.r1a.T1
            int r7 = r11.size()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            jge r8 = new jge
            java.util.List r7 = defpackage.cs.g0(r7)
            r8.<init>(r6, r7)
            r5.<init>(r8)
            r3.add(r5)
            goto L96
        L91:
            defpackage.p23.G()
            r10 = 0
            throw r10
        L96:
            lg7 r3 = defpackage.hwf.a(r3)
        L9a:
            r2.getClass()
            qa r2 = new qa
            r2.<init>(r4, r3)
            boolean r1 = r0.b(r1, r2)
            if (r1 == 0) goto Lb
            jue r10 = defpackage.jue.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd1.o(java.lang.Object):java.lang.Object");
    }
}
