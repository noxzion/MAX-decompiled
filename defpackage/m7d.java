package defpackage;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public final class m7d extends u2 {
    public final /* synthetic */ int c = 1;
    public final /* synthetic */ n7d o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7d(s6d s6dVar, n7d n7dVar) {
        super(9, s6dVar);
        this.o = n7dVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) throws Resources.NotFoundException {
        switch (this.c) {
            case 0:
                e7d e7dVar = (e7d) obj2;
                if (!hhd.f((e7d) obj, e7dVar)) {
                    n7d n7dVar = this.o;
                    n7d.C(n7dVar, e7dVar);
                    n7dVar.onThemeChanged(km4.y0.r(n7dVar));
                    break;
                }
                break;
            default:
                if (((j7d) obj) != ((j7d) obj2)) {
                    n7d n7dVar2 = this.o;
                    n7dVar2.onThemeChanged(n7dVar2.getCurrentTheme());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m7d(n7d n7dVar) {
        j7d j7dVar = j7d.a;
        this.o = n7dVar;
        super(9, j7dVar);
    }
}
