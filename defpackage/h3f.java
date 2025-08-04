package defpackage;

import java.util.Locale;

/* loaded from: classes2.dex */
public final /* synthetic */ class h3f implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ z2f b;

    public /* synthetic */ h3f(z2f z2fVar, int i) {
        this.a = i;
        this.b = z2fVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        z2f z2fVar = this.b;
        Throwable th = (Throwable) obj;
        switch (this.a) {
            case 0:
                Locale locale = Locale.ENGLISH;
                udd.s("j3f", "putConversionInRepository: failed, videoConversion=" + z2fVar, th);
                break;
            default:
                zl3.j(z2fVar.d);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        e3f e3fVar = (e3f) obj;
        z2f z2fVar = this.b;
        b3f b3fVar = null;
        if (z2fVar != null) {
            c3f c3fVar = new c3f();
            a3f a3fVar = z2fVar.a;
            if (a3fVar != null) {
                b3fVar = new b3f();
                b3fVar.a = a3fVar.a;
                f3f f3fVar = a3fVar.b;
                b3fVar.b = f3fVar.a;
                b3fVar.c = f3fVar.b;
                b3fVar.d = f3fVar.c;
                b3fVar.e = f3fVar.d;
            }
            c3fVar.a = b3fVar;
            c3fVar.c = z2fVar.c;
            c3fVar.d = z2fVar.d;
            c3fVar.b = z2fVar.b;
            b3fVar = c3fVar;
        }
        e3fVar.getClass();
        return new y63(2, new uh(e3fVar, 28, b3fVar));
    }
}
