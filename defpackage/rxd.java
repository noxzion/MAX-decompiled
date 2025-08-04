package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rxd extends l5e implements i26 {
    public hud X;
    public List Y;
    public int Z;
    public int w0;
    public int x0;
    public final /* synthetic */ sxd y0;
    public final /* synthetic */ hud z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rxd(sxd sxdVar, hud hudVar, Continuation continuation) {
        super(2, continuation);
        this.y0 = sxdVar;
        this.z0 = hudVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((rxd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new rxd(this.y0, this.z0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 1
            pu3 r1 = defpackage.pu3.a
            int r2 = r13.x0
            jue r3 = defpackage.jue.a
            r4 = 0
            r5 = 0
            sxd r6 = r13.y0
            if (r2 == 0) goto L23
            if (r2 != r0) goto L1b
            int r1 = r13.w0
            int r2 = r13.Z
            java.util.List r7 = r13.Y
            hud r13 = r13.X
            defpackage.wx3.H(r14)
            goto L76
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L23:
            defpackage.wx3.H(r14)
            grd r14 = r6.z0
            java.lang.Object r14 = r14.getValue()
            sed r14 = (defpackage.sed) r14
            java.util.List r7 = r14.b
            int r14 = defpackage.p23.A(r7)
            if (r14 < 0) goto L4c
            r2 = r5
        L37:
            java.lang.Object r8 = r7.get(r2)
            hud r8 = (defpackage.hud) r8
            hud r9 = r13.z0
            long r9 = r9.a
            long r11 = r8.a
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L48
            goto L4f
        L48:
            if (r2 == r14) goto L4c
            int r2 = r2 + r0
            goto L37
        L4c:
            r14 = -1
            r2 = r14
            r8 = r4
        L4f:
            if (r8 != 0) goto L52
            return r3
        L52:
            boolean r14 = r8.w0
            r14 = r14 ^ r0
            t97 r9 = r6.Y
            java.lang.Object r9 = r9.getValue()
            l95 r9 = (defpackage.l95) r9
            long r10 = r8.a
            j73 r9 = r9.d(r10, r14)
            r13.X = r8
            r13.Y = r7
            r13.Z = r2
            r13.w0 = r14
            r13.x0 = r0
            java.lang.Object r13 = defpackage.e07.c(r9, r13)
            if (r13 != r1) goto L74
            return r1
        L74:
            r1 = r14
            r13 = r8
        L76:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r7)
            if (r1 == 0) goto L7f
            r7 = r0
            goto L80
        L7f:
            r7 = r5
        L80:
            r8 = 127(0x7f, float:1.78E-43)
            hud r13 = defpackage.hud.k(r13, r4, r5, r7, r8)
            r14.set(r2, r13)
            grd r13 = r6.z0
            java.lang.Object r2 = r13.getValue()
            sed r2 = (defpackage.sed) r2
            red r7 = r2.a
            sed r8 = defpackage.sed.c
            r2.getClass()
            sed r2 = new sed
            r2.<init>(r7, r14)
            r13.m(r4, r2)
            if (r1 == 0) goto La3
            goto La4
        La3:
            r0 = r5
        La4:
            qed r13 = new qed
            if (r0 == 0) goto Lab
            int r14 = defpackage.phc.n
            goto Lad
        Lab:
            int r14 = defpackage.phc.x
        Lad:
            if (r0 == 0) goto Lb2
            int r0 = defpackage.iaa.c
            goto Lb4
        Lb2:
            int r0 = defpackage.iaa.d
        Lb4:
            r13.<init>(r14, r0)
            l05 r14 = r6.x0
            defpackage.taf.o(r14, r13)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rxd.o(java.lang.Object):java.lang.Object");
    }
}
