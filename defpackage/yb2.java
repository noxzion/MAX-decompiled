package defpackage;

import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yb2 implements i5e {
    public final /* synthetic */ zb2 a;

    public yb2(zb2 zb2Var) {
        this.a = zb2Var;
    }

    @Override // defpackage.i5e
    public final void a() {
        this.a.t(false);
    }

    @Override // defpackage.i5e
    public final Object c(float f, long j, long j2, Continuation continuation) {
        Object value;
        grd grdVar = this.a.A0;
        do {
            value = grdVar.getValue();
            ((Number) value).floatValue();
        } while (!grdVar.b(value, new Float(f)));
        return jue.a;
    }

    @Override // defpackage.i5e
    public final void e(boolean z, boolean z2) {
        this.a.t(z2);
    }

    @Override // defpackage.i5e
    public final Object f(File file, Continuation continuation) {
        zb2 zb2Var = this.a;
        ob2 ob2Var = (ob2) zb2Var.D0.getAndUpdate(new pb2(1));
        jue jueVar = jue.a;
        if (file != null && ob2Var != null) {
            o6a o6aVar = (o6a) ((u98) zb2Var.x0.getValue());
            xs7.E((ou3) o6aVar.k.getValue(), null, null, new n6a(o6aVar, file, null), 3);
            hcd hcdVar = zb2Var.y0;
            Uri uriFromFile = Uri.fromFile(file);
            String string = uriFromFile.toString();
            int i = js.d;
            if (!string.startsWith("content://")) {
                bf5 bf5Var = (bf5) zb2Var.w0.getValue();
                uriFromFile = ((mg5) bf5Var).f(zb2Var.b, gt0.N(uriFromFile));
            }
            hcdVar.g(new fk4(uriFromFile, ob2Var.d));
        }
        return jueVar;
    }

    @Override // defpackage.i5e
    public final String getDownloadContext() {
        ob2 ob2Var = (ob2) this.a.D0.get();
        if (ob2Var == null) {
            return "empty";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ob2Var.a);
        sb.append(ob2Var.b);
        return sb.toString();
    }
}
