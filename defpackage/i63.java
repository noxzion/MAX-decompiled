package defpackage;

import android.graphics.Rect;
import android.media.MediaCodec;
import android.util.Size;
import java.text.Collator;
import java.util.Comparator;

/* loaded from: classes.dex */
public final /* synthetic */ class i63 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i63(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                for (u16 u16Var : (u16[]) this.b) {
                    int iF = gp0.f((Comparable) u16Var.invoke(obj), (Comparable) u16Var.invoke(obj2));
                    if (iF != 0) {
                        return iF;
                    }
                }
                return 0;
            case 1:
                tf3 tf3Var = (tf3) obj2;
                long jN = ((tf3) obj).n();
                xb9 xb9Var = (xb9) this.b;
                int iB = xb9Var.b(jN);
                long j = iB >= 0 ? xb9Var.c[iB] : 0L;
                int iB2 = xb9Var.b(tf3Var.n());
                return pfa.f(j, iB2 >= 0 ? xb9Var.c[iB2] : 0L);
            case 2:
                return kn3.a((tf3) obj, (tf3) obj2, (Collator) ((kn3) this.b).a.e());
            case 3:
                d38 d38Var = (d38) this.b;
                return d38Var.a(obj2) - d38Var.a(obj);
            case 4:
                e38 e38Var = (e38) this.b;
                return e38Var.a(obj2) - e38Var.a(obj);
            case 5:
                ra0 ra0Var = (ra0) obj2;
                ((ga3) this.b).getClass();
                Class cls = ((ra0) obj).a.j;
                int i = 1;
                int i2 = cls == MediaCodec.class ? 2 : cls == b3b.class ? 0 : 1;
                Class cls2 = ra0Var.a.j;
                if (cls2 == MediaCodec.class) {
                    i = 2;
                } else if (cls2 == b3b.class) {
                    i = 0;
                }
                return i2 - i;
            default:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                int width = size.getWidth();
                Rect rect = (Rect) this.b;
                return (Math.abs(size.getHeight() - rect.height()) + Math.abs(width - rect.width())) - (Math.abs(size2.getHeight() - rect.height()) + Math.abs(size2.getWidth() - rect.width()));
        }
    }
}
