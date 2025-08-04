package defpackage;

import android.view.Surface;
import java.util.Objects;
import java.util.concurrent.Executor;
import one.me.sdk.transfer.domain.UploadException;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;
import ru.ok.tamtam.media.converter.VideoConverterException;

/* loaded from: classes2.dex */
public final /* synthetic */ class cwe implements bid, fx4 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ cwe(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = obj3;
    }

    @Override // defpackage.fx4
    public void a(Surface surface) {
        Executor executor;
        vj4 vj4Var = (vj4) this.c;
        int iT = hr1.t(vj4Var.b);
        sn1 sn1Var = (sn1) this.o;
        if (iT != 0) {
            if (iT == 1) {
                y4e y4eVar = (y4e) this.b;
                if (y4eVar.a()) {
                    Objects.toString(y4eVar, "EMPTY");
                    sn1Var.b(null);
                    vj4Var.e();
                    return;
                } else {
                    vj4Var.g = surface;
                    Objects.toString(surface);
                    y4eVar.b(surface, (Executor) vj4Var.d, new jv1(10, vj4Var));
                    vj4Var.b = 4;
                    sn1Var.b((xx4) vj4Var.f);
                    return;
                }
            }
            if (iT != 2) {
                if (iT == 3) {
                    if (((fx4) vj4Var.j) != null && (executor = (Executor) vj4Var.i) != null) {
                        executor.execute(new zbe(vj4Var, 8, surface));
                    }
                    Objects.toString(surface);
                    return;
                }
                if (iT != 4) {
                    throw new IllegalStateException("State " + sxe.u(vj4Var.b) + " is not handled");
                }
            }
        }
        sn1Var.b(null);
    }

    @Override // defpackage.bid
    public void j(ihd ihdVar) throws Throwable {
        Object obj = this.o;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (this.a) {
            case 0:
                ewe eweVar = (ewe) obj2;
                eweVar.getClass();
                wve wveVar = (wve) obj;
                udd.p("ewe", "copyFromUri: started for uri=%s", wveVar.a.a);
                fwe fweVar = wveVar.a;
                eq3 eq3Var = (eq3) obj3;
                String strA = ((xh0) ((u98) eweVar.g.g.getValue())).a(fweVar.a, eq3Var.c);
                if (!zl3.f(strA)) {
                    if (!ihdVar.h()) {
                        ihdVar.onError(new UploadException("failed to copy file"));
                        break;
                    }
                } else {
                    udd.p("ewe", "copyFromUri: finished for uri=%s", fweVar.a);
                    if (!ihdVar.h()) {
                        vve vveVarB = wveVar.b();
                        vveVarB.b = strA;
                        vveVarB.c = eq3Var.c;
                        vveVarB.f = eq3Var.b;
                        ihdVar.a(new wve(vveVarB));
                        break;
                    }
                }
                break;
            case 1:
                j3f j3fVar = (j3f) obj2;
                j3fVar.getClass();
                z2f z2fVar = (z2f) obj;
                udd.p("j3f", "copyFromUri: started for uri = %s", z2fVar.a.a);
                a3f a3fVar = z2fVar.a;
                String strA2 = ((xh0) j3fVar.a).a(a3fVar.a, ((eq3) obj3).c);
                if (!zl3.f(strA2)) {
                    if (!ihdVar.h()) {
                        ihdVar.onError(new VideoConverterException("failed to copy file"));
                        break;
                    }
                } else {
                    udd.p("j3f", "copyFromUri: finished for uri = %s", a3fVar.a);
                    if (!ihdVar.h()) {
                        e06 e06VarA = z2fVar.a();
                        e06VarA.c = strA2;
                        ihdVar.a(new z2f(e06VarA));
                        break;
                    }
                }
                break;
            default:
                WaitingRoomParticipants.loadWaitingParticipantIdsPageSingle$lambda$6((gx0) obj2, (dn1) obj, (WaitingRoomParticipants) obj3, ihdVar);
                break;
        }
    }
}
