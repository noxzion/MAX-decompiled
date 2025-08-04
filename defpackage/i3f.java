package defpackage;

import ru.ok.tamtam.media.converter.VideoConverterException;

/* loaded from: classes2.dex */
public final /* synthetic */ class i3f implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ j3f b;

    public /* synthetic */ i3f(j3f j3fVar, int i) {
        this.a = i;
        this.b = j3fVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws InterruptedException {
        int i = this.a;
        j3f j3fVar = this.b;
        switch (i) {
            case 1:
                xi4 xi4Var = (xi4) obj;
                synchronized (j3fVar) {
                    j3fVar.h.a(xi4Var);
                }
                return;
            default:
                z2f z2fVar = (z2f) obj;
                iu7.a0(new w63(j3fVar.b.a(), 2, new h3f(z2fVar, 2)).l(), z3d.j, new h3f(z2fVar, 0), new f5(22, z2fVar));
                return;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) throws Throwable {
        dhd dhdVarG;
        j3f j3fVar = this.b;
        int i = 2;
        int i2 = 1;
        int i3 = this.a;
        z2f z2fVar = (z2f) obj;
        j3fVar.getClass();
        switch (i3) {
            case 0:
                if (z2fVar.b && zl3.f(z2fVar.d)) {
                    udd.p("j3f", "convertVideo: exists result = %s", z2fVar);
                    return dhd.g(z2fVar);
                }
                udd.p("j3f", "convertVideo: start convert = %s", z2fVar);
                if (r1g.p(z2fVar.c)) {
                    eq3 eq3VarC = ((xh0) j3fVar.a).c(z2fVar.a.a);
                    if (eq3VarC == null) {
                        dhdVarG = dhd.f(new VideoConverterException("failed to prepare videoConversion files"));
                    } else if (eq3VarC.b == 0) {
                        dhdVarG = dhd.f(new VideoConverterException("content is zero length"));
                    } else {
                        String str = eq3VarC.e;
                        if (r1g.p(str)) {
                            dhdVarG = new mv9(1, new cwe(j3fVar, z2fVar, eq3VarC, i2)).m(j3fVar.g.a).i(j3fVar.f);
                        } else {
                            e06 e06VarA = z2fVar.a();
                            e06VarA.c = str;
                            dhdVarG = dhd.g(new z2f(e06VarA));
                        }
                    }
                } else {
                    dhdVarG = dhd.g(z2fVar);
                }
                return new mhd(new mhd(new phd(new mhd(dhdVarG, new i3f(j3fVar, i), 2), new i3f(j3fVar, 3), 0), new h3f(z2fVar, 1), 1), new i3f(j3fVar, i), 2);
            default:
                return new mv9(1, new joc(j3fVar, 21, z2fVar)).m(j3fVar.e.a).i(j3fVar.f);
        }
    }
}
