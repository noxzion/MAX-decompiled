package defpackage;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class fbc extends rd4 {
    public final boolean c;
    public final wr6 d;
    public final z4b e;
    public boolean f;
    public final w37 g;
    public final /* synthetic */ gbc h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fbc(gbc gbcVar, ah0 ah0Var, z4b z4bVar, boolean z, wr6 wr6Var) {
        super(ah0Var);
        this.h = gbcVar;
        this.f = false;
        this.e = z4bVar;
        ji0 ji0Var = (ji0) z4bVar;
        Boolean bool = ji0Var.a.s;
        this.c = bool != null ? bool.booleanValue() : z;
        this.d = wr6Var;
        this.g = new w37(gbcVar.a, new u5g(24, this));
        ji0Var.a(new um6(this, ah0Var, false, 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    @Override // defpackage.ah0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(int r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fbc.h(int, java.lang.Object):void");
    }

    public final at6 m(ax4 ax4Var, hbc hbcVar, ii5 ii5Var, String str) {
        String str2;
        long j;
        z4b z4bVar = this.e;
        if (!((ji0) z4bVar).c.i(z4bVar, "ResizeAndRotateProducer")) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        ax4Var.n0();
        sb.append(ax4Var.Y);
        sb.append("x");
        ax4Var.n0();
        sb.append(ax4Var.Z);
        String string = sb.toString();
        if (hbcVar != null) {
            str2 = hbcVar.a + "x" + hbcVar.b;
        } else {
            str2 = "Unspecified";
        }
        HashMap map = new HashMap();
        ax4Var.n0();
        map.put("Image format", String.valueOf(ax4Var.c));
        map.put("Original size", string);
        map.put("Requested size", str2);
        w37 w37Var = this.g;
        synchronized (w37Var) {
            j = w37Var.i - w37Var.h;
        }
        map.put("queueTime", String.valueOf(j));
        map.put("Transcoder id", str);
        map.put("Transcoding result", String.valueOf(ii5Var));
        return new at6(map);
    }
}
