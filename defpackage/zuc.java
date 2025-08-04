package defpackage;

import java.io.IOException;

/* loaded from: classes.dex */
public final class zuc extends iic {
    public final zv0 A0;
    public final yuc w0;
    public final iv0 x0;
    public final xuc y0;
    public final byte[] z0;

    public zuc(yuc yucVar, iv0 iv0Var, xuc xucVar, byte[] bArr) {
        this.w0 = yucVar;
        this.x0 = iv0Var;
        this.y0 = xucVar;
        this.z0 = bArr;
        this.A0 = new zv0(iv0Var, yucVar.b, bArr, xucVar);
    }

    @Override // defpackage.iic
    public final void b() {
        this.A0.j = true;
    }

    @Override // defpackage.iic
    public final Object d() throws IOException {
        this.A0.a();
        xuc xucVar = this.y0;
        if (xucVar == null) {
            return null;
        }
        xucVar.X++;
        ((ll4) xucVar.a).b(xucVar.b(), xucVar.b, xucVar.o);
        return null;
    }
}
