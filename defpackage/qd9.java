package defpackage;

import android.content.res.Resources;
import android.net.Uri;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import ru.ok.messages.media.mediabar.ActLocalMedias;

/* loaded from: classes2.dex */
public final /* synthetic */ class qd9 implements of3, bid {
    public final /* synthetic */ int a;
    public final /* synthetic */ vd9 b;

    public /* synthetic */ qd9(vd9 vd9Var, int i) {
        this.a = i;
        this.b = vd9Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws Resources.NotFoundException {
        final qjb qjbVar;
        final int i = 1;
        final vd9 vd9Var = this.b;
        final int i2 = 0;
        switch (this.a) {
            case 0:
                vd9Var.getClass();
                int i3 = cic.D;
                ActLocalMedias actLocalMedias = (ActLocalMedias) vd9Var.c;
                actLocalMedias.getClass();
                Handler handler = a06.h;
                a06.H(0, actLocalMedias, actLocalMedias.getString(i3));
                break;
            case 1:
            default:
                final ud9 ud9Var = (ud9) obj;
                vd9Var.getClass();
                udd.n("vd9", "initVideoLocalMediasResult doOnSuccess");
                vd9Var.Z = ud9Var.c;
                long j = ud9Var.a;
                vd9Var.w0 = j;
                vd9Var.x0 = ud9Var.b;
                if (j == 0) {
                    udd.n("vd9", "videoDuration == 0 -> hide controls");
                    vd9Var.f2(new sr1(11));
                } else if (ud9Var.d) {
                    udd.n("vd9", "showQualityButton == true");
                    vd9Var.f2(new t26() { // from class: td9
                        @Override // defpackage.t26
                        public final Object apply(Object obj2) {
                            nl7 nl7Var = (nl7) obj2;
                            switch (i2) {
                                case 0:
                                    vd9 vd9Var2 = vd9Var;
                                    vd9Var2.getClass();
                                    ud9 ud9Var2 = (ud9) ud9Var;
                                    nl7Var.j = ud9Var2.b.a;
                                    nl7Var.a = true;
                                    nl7Var.b = true;
                                    nl7Var.a();
                                    nl7Var.c = false;
                                    nl7Var.p = vd9Var2.x0.d;
                                    nl7Var.q = ud9Var2.e;
                                    break;
                                default:
                                    vd9 vd9Var3 = vd9Var;
                                    vd9Var3.getClass();
                                    nl7Var.a = false;
                                    nl7Var.b = true;
                                    nl7Var.c = false;
                                    nl7Var.j = (qjb) ud9Var;
                                    nl7Var.a();
                                    nl7Var.p = vd9Var3.x0.d;
                                    break;
                            }
                            return nl7Var;
                        }
                    });
                } else {
                    udd.n("vd9", "showQualityButton == false");
                    if (vd9Var.Z.isEmpty()) {
                        udd.n("vd9", "allowedQualities is empty -> set default 480p");
                        qjbVar = qjb.P_480;
                    } else {
                        qjbVar = vd9Var.x0.a;
                    }
                    vd9Var.f2(new t26() { // from class: td9
                        @Override // defpackage.t26
                        public final Object apply(Object obj2) {
                            nl7 nl7Var = (nl7) obj2;
                            switch (i) {
                                case 0:
                                    vd9 vd9Var2 = vd9Var;
                                    vd9Var2.getClass();
                                    ud9 ud9Var2 = (ud9) qjbVar;
                                    nl7Var.j = ud9Var2.b.a;
                                    nl7Var.a = true;
                                    nl7Var.b = true;
                                    nl7Var.a();
                                    nl7Var.c = false;
                                    nl7Var.p = vd9Var2.x0.d;
                                    nl7Var.q = ud9Var2.e;
                                    break;
                                default:
                                    vd9 vd9Var3 = vd9Var;
                                    vd9Var3.getClass();
                                    nl7Var.a = false;
                                    nl7Var.b = true;
                                    nl7Var.c = false;
                                    nl7Var.j = (qjb) qjbVar;
                                    nl7Var.a();
                                    nl7Var.p = vd9Var3.x0.d;
                                    break;
                            }
                            return nl7Var;
                        }
                    });
                }
                nd9 nd9Var = vd9Var.c;
                if (nd9Var != null) {
                    ((ActLocalMedias) nd9Var).o0(!vd9Var.x0.d, false);
                    break;
                }
                break;
            case 2:
                vd9Var.getClass();
                int i4 = cic.D;
                ActLocalMedias actLocalMedias2 = (ActLocalMedias) vd9Var.c;
                actLocalMedias2.getClass();
                Handler handler2 = a06.h;
                a06.H(0, actLocalMedias2, actLocalMedias2.getString(i4));
                break;
            case 3:
                vd9Var.getClass();
                udd.u("vd9", (Throwable) obj, "startCrop error", new Object[0]);
                int i5 = cic.D;
                ActLocalMedias actLocalMedias3 = (ActLocalMedias) vd9Var.c;
                actLocalMedias3.getClass();
                Handler handler3 = a06.h;
                a06.H(0, actLocalMedias3, actLocalMedias3.getString(i5));
                break;
        }
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Throwable {
        f3f f3fVar;
        f3f f3fVar2;
        vd9 vd9Var = this.b;
        String strA = vd9Var.X.a();
        ActLocalMedias actLocalMedias = (ActLocalMedias) vd9Var.c;
        actLocalMedias.getClass();
        hi5 hi5VarV = x87.V(actLocalMedias, Uri.parse(strA));
        Collections.emptyList();
        if (hi5VarV.c == 0 || ihdVar.h()) {
            return;
        }
        l10 l10Var = new l10(1);
        Object next = null;
        l10Var.a = null;
        l10Var.b = 0.0f;
        l10Var.c = 1.0f;
        l10Var.d = false;
        f3f f3fVar3 = new f3f(l10Var);
        rwc rwcVarH = vd9Var.A0.h(vd9Var.X);
        if (rwcVarH != null && (f3fVar2 = rwcVarH.b) != null) {
            l10 l10Var2 = new l10(1);
            l10Var2.a = f3fVar2.a;
            l10Var2.b = f3fVar2.b;
            l10Var2.c = f3fVar2.c;
            l10Var2.d = f3fVar2.d;
            f3fVar3 = new f3f(l10Var2);
        }
        if (ihdVar.h()) {
            return;
        }
        ArrayList arrayListY = ete.y(Uri.parse(vd9Var.X.a()), actLocalMedias, (xh0) ((o2a) ((k93) actLocalMedias.O0.b)).getAccessor().c(xh0.class));
        if (arrayListY == null) {
            arrayListY = new ArrayList();
        } else {
            Collections.sort(arrayListY, rjb.g);
        }
        ArrayList arrayList = arrayListY;
        boolean z = arrayList.size() > 1;
        if (arrayList.size() > 0 && f3fVar3.a == null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    qjb qjbVar = ((rjb) next).a;
                    do {
                        Object next2 = it.next();
                        qjb qjbVar2 = ((rjb) next2).a;
                        if (qjbVar.compareTo(qjbVar2) > 0) {
                            next = next2;
                            qjbVar = qjbVar2;
                        }
                    } while (it.hasNext());
                }
            }
            rjb rjbVar = (rjb) next;
            qjb qjbVar3 = vd9Var.Y.a;
            if (rjbVar != null) {
                qjb qjbVar4 = rjbVar.a;
                if (qjbVar4.compareTo(qjbVar3) >= 0) {
                    qjbVar3 = qjbVar4;
                }
            }
            l10 l10VarA = f3fVar3.a();
            l10VarA.a = qjbVar3;
            f3fVar3 = new f3f(l10VarA);
        }
        if (hi5VarV.b) {
            f3fVar = f3fVar3;
        } else {
            l10 l10VarA2 = f3fVar3.a();
            l10VarA2.d = true;
            f3fVar = new f3f(l10VarA2);
        }
        ihdVar.a(new ud9(hi5VarV.c, f3fVar, arrayList, z, hi5VarV.b));
    }
}
