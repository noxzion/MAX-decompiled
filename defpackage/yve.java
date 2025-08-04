package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import one.me.sdk.transfer.domain.UploadException;

/* loaded from: classes2.dex */
public final /* synthetic */ class yve implements j26, of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ewe b;

    public /* synthetic */ yve(ewe eweVar, int i) {
        this.a = i;
        this.b = eweVar;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 2:
                this.b.b((wve) obj);
                return;
            case 5:
                wve wveVar = (wve) obj;
                ewe eweVar = this.b;
                eweVar.getClass();
                if (wveVar.a()) {
                    fwe fweVar = wveVar.a;
                    int i = fweVar.c;
                    if (i == 6 || sxe.a(i)) {
                        eweVar.d(fweVar);
                        return;
                    } else {
                        eweVar.b(wveVar);
                        return;
                    }
                }
                return;
            default:
                ewe eweVar2 = this.b;
                xi4 xi4Var = (xi4) obj;
                synchronized (eweVar2) {
                    eweVar2.i.a(xi4Var);
                }
                return;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) throws Throwable {
        ibe bm9Var;
        int i;
        int i2 = 5;
        int i3 = 4;
        int i4 = 3;
        final ewe eweVar = this.b;
        int i5 = 2;
        final int i6 = 1;
        final int i7 = 0;
        switch (this.a) {
            case 0:
                wve wveVar = (wve) obj;
                eweVar.getClass();
                udd.p("ewe", "prepareUploadFiles: started for upload=%s", wveVar);
                if (!r1g.p(wveVar.b)) {
                    return dhd.g(wveVar);
                }
                eq3 eq3VarC = ((xh0) ((u98) eweVar.g.g.getValue())).c(wveVar.a.a);
                if (eq3VarC == null) {
                    return dhd.f(new UploadException("failed to prepare upload files"));
                }
                long j = eq3VarC.b;
                if (j == 0) {
                    return dhd.f(new UploadException("content is zero length"));
                }
                String str = eq3VarC.e;
                if (r1g.p(str)) {
                    udd.p("ewe", "prepareUploadFiles: need copy for upload=%s", wveVar);
                    mv9 mv9Var = new mv9(1, new cwe(eweVar, wveVar, eq3VarC, 0));
                    qmc qmcVar = eweVar.f;
                    return mv9Var.m(qmcVar).i(qmcVar);
                }
                vve vveVarB = wveVar.b();
                vveVarB.c = eq3VarC.c;
                vveVarB.b = str;
                vveVarB.f = j;
                return dhd.g(new wve(vveVarB));
            case 1:
                final wve wveVar2 = (wve) obj;
                eweVar.getClass();
                qmc qmcVarB = cnc.b();
                int i8 = wveVar2.a.c;
                boolean z = i8 == 3;
                qmc qmcVar2 = eweVar.f;
                return (z || sxe.a(i8)) ? new mv9(2, new Callable() { // from class: awe
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        wve wveVar3 = wveVar2;
                        ewe eweVar2 = eweVar;
                        int i9 = i6;
                        eweVar2.getClass();
                        switch (i9) {
                            case 0:
                                vve vveVarB2 = wveVar3.b();
                                String absolutePath = wveVar3.b;
                                zpe zpeVar = eweVar2.g;
                                try {
                                    udd.p("ewe", "resizeSticker: path = %s", absolutePath);
                                    File fileA = ((bf5) zpeVar.f.getValue()).a("png");
                                    if (zpeVar.f(absolutePath, fileA.getAbsolutePath())) {
                                        udd.p("ewe", "resizeSticker: resized for path = %s", absolutePath);
                                        absolutePath = fileA.getAbsolutePath();
                                    } else {
                                        udd.p("ewe", "resizeSticker: no resize needed for path = %s", absolutePath);
                                    }
                                } catch (IOException e) {
                                    udd.s("ewe", "resizeSticker: failed", e);
                                }
                                vveVarB2.b = absolutePath;
                                return new wve(vveVarB2);
                            default:
                                vve vveVarB3 = wveVar3.b();
                                String absolutePath2 = wveVar3.b;
                                zpe zpeVar2 = eweVar2.g;
                                try {
                                    udd.p("ewe", "resizePhoto: path = %s", absolutePath2);
                                    File fileA2 = ((bf5) zpeVar2.f.getValue()).a("jpg");
                                    if (at7.I(((xh0) ((u98) zpeVar2.g.getValue())).c, absolutePath2, fileA2.getAbsolutePath())) {
                                        udd.p("ewe", "resizePhoto: resized for path = %s", absolutePath2);
                                        absolutePath2 = fileA2.getAbsolutePath();
                                    } else {
                                        udd.p("ewe", "resizePhoto: no resize needed for path = %s", absolutePath2);
                                    }
                                } catch (IOException e2) {
                                    udd.s("ewe", "resizePhoto: failed", e2);
                                }
                                vveVarB3.b = absolutePath2;
                                return new wve(vveVarB3);
                        }
                    }
                }).m(qmcVarB).i(qmcVar2) : sxe.b(i8) ? new mv9(2, new Callable() { // from class: awe
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        wve wveVar3 = wveVar2;
                        ewe eweVar2 = eweVar;
                        int i9 = i7;
                        eweVar2.getClass();
                        switch (i9) {
                            case 0:
                                vve vveVarB2 = wveVar3.b();
                                String absolutePath = wveVar3.b;
                                zpe zpeVar = eweVar2.g;
                                try {
                                    udd.p("ewe", "resizeSticker: path = %s", absolutePath);
                                    File fileA = ((bf5) zpeVar.f.getValue()).a("png");
                                    if (zpeVar.f(absolutePath, fileA.getAbsolutePath())) {
                                        udd.p("ewe", "resizeSticker: resized for path = %s", absolutePath);
                                        absolutePath = fileA.getAbsolutePath();
                                    } else {
                                        udd.p("ewe", "resizeSticker: no resize needed for path = %s", absolutePath);
                                    }
                                } catch (IOException e) {
                                    udd.s("ewe", "resizeSticker: failed", e);
                                }
                                vveVarB2.b = absolutePath;
                                return new wve(vveVarB2);
                            default:
                                vve vveVarB3 = wveVar3.b();
                                String absolutePath2 = wveVar3.b;
                                zpe zpeVar2 = eweVar2.g;
                                try {
                                    udd.p("ewe", "resizePhoto: path = %s", absolutePath2);
                                    File fileA2 = ((bf5) zpeVar2.f.getValue()).a("jpg");
                                    if (at7.I(((xh0) ((u98) zpeVar2.g.getValue())).c, absolutePath2, fileA2.getAbsolutePath())) {
                                        udd.p("ewe", "resizePhoto: resized for path = %s", absolutePath2);
                                        absolutePath2 = fileA2.getAbsolutePath();
                                    } else {
                                        udd.p("ewe", "resizePhoto: no resize needed for path = %s", absolutePath2);
                                    }
                                } catch (IOException e2) {
                                    udd.s("ewe", "resizePhoto: failed", e2);
                                }
                                vveVarB3.b = absolutePath2;
                                return new wve(vveVarB3);
                        }
                    }
                }).m(qmcVarB).i(qmcVar2) : dhd.g(wveVar2);
            case 2:
            case 5:
            default:
                return eweVar.e((fwe) obj);
            case 3:
                wve wveVar3 = (wve) obj;
                eweVar.getClass();
                if (!r1g.p(wveVar3.d)) {
                    udd.q("ewe", "requestUrlSingle: already have upload url" + wveVar3);
                    return dhd.g(wveVar3);
                }
                udd.q("ewe", "requestUrlSingle: request upload url" + wveVar3);
                int i9 = wveVar3.a.c;
                switch (hr1.t(i9)) {
                    case 1:
                        bm9Var = new bm9(1, 1);
                        break;
                    case 2:
                    case 6:
                        bm9Var = new bm9(Boolean.FALSE);
                        break;
                    case 3:
                        bm9Var = new bm9(Boolean.TRUE);
                        break;
                    case 4:
                        bm9Var = new pn2();
                        break;
                    case 5:
                        bm9Var = new bm9(3, 1);
                        break;
                    case 7:
                        bm9Var = new bm9((dfa) null, 11);
                        break;
                    case 8:
                        bm9Var = new bm9(2, 1);
                        break;
                    default:
                        throw new UploadException("tamRequestFromUploadType, can't request url for unknown media type= ".concat(sxe.s(i9)));
                }
                phd phdVarH = ((gy9) eweVar.e).L(bm9Var, eweVar.f).h(new bwe(wveVar3, 1));
                lce lceVar = eweVar.c;
                lceVar.getClass();
                return phdVarH.j(new ice(lceVar, 1, 0));
            case 4:
                wve wveVar4 = (wve) obj;
                eweVar.getClass();
                udd.p("ewe", "uploadFileObservable: upload=%s", wveVar4);
                int i10 = wveVar4.a.c;
                String str2 = (i10 == 5 || sxe.b(i10)) ? wveVar4.c : null;
                switch (hr1.t(i10)) {
                    case 1:
                        i = 3;
                        break;
                    case 2:
                    case 3:
                    case 6:
                        i = 1;
                        break;
                    case 4:
                        i = 4;
                        break;
                    case 5:
                        i = 2;
                        break;
                    case 7:
                        i = 5;
                        break;
                    default:
                        throw new UploadException("unknown http type for upload type ".concat(sxe.s(i10)));
                }
                nce nceVar = eweVar.b;
                nceVar.getClass();
                t97 t97Var = nceVar.a;
                String str3 = wveVar4.b;
                String str4 = wveVar4.d;
                qmc qmcVar3 = eweVar.f;
                ps9 ps9Var = new ps9(new kt9(new au9(new rm6(t97Var, i, str3, str2, str4, qmcVar3).r(qmcVar3), new ph0(eweVar, i10, wveVar4, 14), 3), z3d.j, new joc(eweVar, 10, wveVar4), z3d.i), new vd4(new AtomicLong(), TimeUnit.MILLISECONDS, 500L, new are(10)), 1);
                ((i03) eweVar.d).getClass();
                return new au9(new au9(ps9Var, new i95(TimeUnit.DAYS.toMillis(7L), wveVar4.i, 3), 4), new sic(25, eweVar.c), 6);
            case 6:
                fwe fweVar = (fwe) obj;
                ax7 ax7VarD = eweVar.a.d(fweVar);
                are areVar = new are(8);
                gf6 gf6Var = z3d.j;
                z26 z26Var = z3d.i;
                return new xx7(new zx7(new zx7(new zx7(ax7VarD, areVar, gf6Var, z26Var), gf6Var, new are(9), z26Var), gf6Var, gf6Var, new zve(fweVar, 0)));
            case 7:
                wve wveVar5 = (wve) obj;
                eweVar.getClass();
                return wveVar5.a() ? ms9.m(wveVar5) : new kt9(new lx7(new mhd(new phd(new mhd(new phd(new phd(dhd.g(wveVar5).m(eweVar.f), new yve(eweVar, i7), 0), new yve(eweVar, i6), 0), new yve(eweVar, i5), 2), new yve(eweVar, i4), 0), new yve(eweVar, i5), 2), new yve(eweVar, i3), 3), new yve(eweVar, i2), z3d.j, z3d.i);
        }
    }
}
