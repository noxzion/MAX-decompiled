package defpackage;

import java.util.Locale;

/* loaded from: classes2.dex */
public final /* synthetic */ class g3f implements of3, j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a3f b;

    public /* synthetic */ g3f(a3f a3fVar, int i) {
        this.a = i;
        this.b = a3fVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Locale locale = Locale.ENGLISH;
        udd.s("j3f", "removeFromRepository: failed conversionData = " + this.b, (Throwable) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 1:
                e3f e3fVar = (e3f) obj;
                a3f a3fVar = this.b;
                String str = a3fVar.a;
                f3f f3fVar = a3fVar.b;
                qjb qjbVar = f3fVar.a;
                e3fVar.getClass();
                pec pecVarA = pec.a(5, "SELECT * FROM video_conversions WHERE source_uri=? AND quality=? AND start_trim_position=? AND end_trim_position=? AND mute=?");
                if (str == null) {
                    pecVarA.W(1);
                } else {
                    pecVarA.f(1, str);
                }
                pecVarA.j(2, qjbVar.b);
                pecVarA.h(3, f3fVar.b);
                pecVarA.h(4, f3fVar.c);
                pecVarA.j(5, f3fVar.d ? 1L : 0L);
                return new ox7(new auf(e3fVar, pecVarA, 1));
            default:
                e3f e3fVar2 = (e3f) obj;
                a3f a3fVar2 = this.b;
                String str2 = a3fVar2.a;
                f3f f3fVar2 = a3fVar2.b;
                qjb qjbVar2 = f3fVar2.a;
                e3fVar2.getClass();
                return new y63(2, new d3f(e3fVar2, str2, qjbVar2, f3fVar2.b, f3fVar2.c, f3fVar2.d));
        }
    }
}
