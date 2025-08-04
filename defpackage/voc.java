package defpackage;

import java.util.EnumMap;

/* loaded from: classes2.dex */
public final class voc implements s16 {
    public final /* synthetic */ zoc a;
    public final /* synthetic */ toc b;
    public final /* synthetic */ boolean c = true;

    public voc(zoc zocVar, toc tocVar) {
        this.a = zocVar;
        this.b = tocVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        zoc zocVar = this.a;
        qoc qocVarD = zocVar.d(this.b);
        if (this.c) {
            EnumMap enumMap = zocVar.z0;
            EnumMap enumMap2 = zocVar.y0;
            toc tocVar = this.b;
            zoc.a(tocVar, enumMap, enumMap2, new yoc(qocVarD, zocVar, tocVar, zocVar, qocVarD));
        } else {
            qocVarD.setVisibility(8);
            zocVar.removeView(qocVarD);
        }
        return Boolean.TRUE;
    }
}
