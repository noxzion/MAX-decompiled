package defpackage;

import android.net.Uri;
import java.io.IOException;

/* loaded from: classes.dex */
public final class wuc extends iic {
    public final /* synthetic */ qz3 w0;
    public final /* synthetic */ yz3 x0;
    public final /* synthetic */ avc y0;

    public wuc(avc avcVar, iv0 iv0Var, yz3 yz3Var) {
        this.y0 = avcVar;
        this.w0 = iv0Var;
        this.x0 = yz3Var;
    }

    @Override // defpackage.iic
    public final Object d() throws IOException {
        lja ljaVar = this.y0.b;
        qz3 qz3Var = this.w0;
        fsd fsdVar = new fsd(qz3Var);
        yi7.b.getAndIncrement();
        fsdVar.b = 0L;
        tz3 tz3Var = new tz3(fsdVar, this.x0);
        try {
            tz3Var.m();
            Uri uri = qz3Var.getUri();
            uri.getClass();
            Object objK = ljaVar.k(uri, tz3Var);
            oze.h(tz3Var);
            objK.getClass();
            return (qg5) objK;
        } catch (Throwable th) {
            oze.h(tz3Var);
            throw th;
        }
    }
}
