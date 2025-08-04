package defpackage;

import android.media.projection.MediaProjectionManager;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.calls.ui.bottomsheet.exit.RecordExitBottomSheet;
import one.me.calls.ui.bottomsheet.more.CallMoreBottomSheet;
import one.me.calls.ui.bottomsheet.raisehand.RaiseHandActionBottomSheet;
import one.me.calls.ui.bottomsheet.record.StartRecordBottomSheet;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import ru.ok.android.externcalls.sdk.record.RecordManager;

/* loaded from: classes.dex */
public final class tg1 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ CallScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg1(Continuation continuation, CallScreen callScreen) {
        super(2, continuation);
        this.Y = callScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        tg1 tg1Var = (tg1) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        tg1Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        tg1 tg1Var = new tg1(continuation, this.Y);
        tg1Var.X = obj;
        return tg1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v18, types: [rr3] */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v46 */
    /* JADX WARN: Type inference failed for: r14v47 */
    /* JADX WARN: Type inference failed for: r14v48 */
    /* JADX WARN: Type inference failed for: r14v8, types: [rr3] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v14, types: [rr3] */
    /* JADX WARN: Type inference failed for: r15v21 */
    /* JADX WARN: Type inference failed for: r15v22, types: [rr3] */
    /* JADX WARN: Type inference failed for: r15v28 */
    /* JADX WARN: Type inference failed for: r15v29, types: [rr3] */
    /* JADX WARN: Type inference failed for: r15v36 */
    /* JADX WARN: Type inference failed for: r15v37, types: [rr3] */
    /* JADX WARN: Type inference failed for: r15v91 */
    /* JADX WARN: Type inference failed for: r15v92 */
    /* JADX WARN: Type inference failed for: r15v93 */
    /* JADX WARN: Type inference failed for: r15v94 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Boolean, x54] */
    /* JADX WARN: Type inference failed for: r4v1, types: [sgc] */
    /* JADX WARN: Type inference failed for: r4v2, types: [sgc] */
    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long l;
        int i = 2;
        int i2 = 1;
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof wh1) {
            wh1 wh1Var = (wh1) sg9Var;
            smc smcVar = CallScreen.T0;
            CallScreen callScreen = this.Y;
            callScreen.getClass();
            if (wh1Var instanceof th1) {
                g21 g21Var = ((th1) wh1Var).C;
                mq3 mq3VarB = pfa.a(1).d().h(g21Var.a).b();
                if (g21Var.d != null) {
                    mq3VarB.f(r1.x, r1.y);
                }
                mq3VarB.e(g21Var.b).build().q(callScreen);
            } else if (wh1Var instanceof uh1) {
                oed oedVarV0 = callScreen.v0();
                int iB = callScreen.u0().k.b();
                oedVarV0.getClass();
                oed.b(fh1.a, new mz4((uh1) wh1Var, callScreen, iB, i2));
            } else if (wh1Var instanceof vh1) {
                oed oedVarV02 = callScreen.v0();
                int iB2 = callScreen.u0().k.b();
                oedVarV02.getClass();
                oed.b(fh1.b, new mz4(callScreen, (vh1) wh1Var, iB2, i));
            } else {
                if (wh1Var instanceof jh1) {
                    y11 y11Var = callScreen.z0().s().f;
                    Long l2 = y11Var != null ? y11Var.a : null;
                    if (l2 != null) {
                        iq1 iq1VarT0 = callScreen.t0();
                        String str = callScreen.z0().s().a;
                        boolean z = callScreen.z0().s().g;
                        iq1VarT0.getClass();
                        iq1.c(iq1VarT0, "PROFILE_OPENED", str, null, null, null, null, z, 60);
                        oc1.c.P1().b(us8.j(l2.longValue(), ":profile?id=", "&type=local_chat"), null);
                    }
                } else if (wh1Var instanceof ih1) {
                    aj1 aj1VarZ0 = callScreen.z0();
                    y11 y11Var2 = aj1VarZ0.s().f;
                    if (y11Var2 != null && (l = y11Var2.a) != null) {
                        long jLongValue = l.longValue();
                        iq1 iq1Var = (iq1) aj1VarZ0.z0.getValue();
                        String str2 = aj1VarZ0.s().a;
                        boolean z2 = aj1VarZ0.s().g;
                        iq1Var.getClass();
                        iq1.c(iq1Var, "CHAT_OPENED", str2, null, null, null, null, z2, 60);
                        oc1.c.getClass();
                        taf.o(aj1VarZ0.Q0, new a34(":chats?id=" + jLongValue + "&type=local"));
                    }
                } else if (wh1Var instanceof ch1) {
                    callScreen.p0(true);
                } else if (wh1Var instanceof rh1) {
                    boolean z3 = ((rh1) wh1Var).C;
                    boolean zA = callScreen.z0().s().i.a();
                    if (!z3 && zA) {
                        callScreen.z0().w(false, null);
                    } else if (!z3 || !zA) {
                        Object systemService = callScreen.requireActivity().getSystemService("media_projection");
                        MediaProjectionManager mediaProjectionManager = systemService instanceof MediaProjectionManager ? (MediaProjectionManager) systemService : null;
                        if (mediaProjectionManager == null) {
                            aj1 aj1VarZ02 = callScreen.z0();
                            aj1VarZ02.getClass();
                            taf.o(aj1VarZ02.Q0, wh1.p);
                        } else {
                            callScreen.startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 1);
                        }
                    }
                } else if (wh1Var instanceof mh1) {
                    aj1 aj1VarZ03 = callScreen.z0();
                    CharSequence charSequence = ((mh1) wh1Var).C;
                    po1 po1Var = aj1VarZ03.c;
                    po1Var.getClass();
                    RecordManager.StartParams startParamsBuild = new RecordManager.StartParams.Builder().isStream(false).withName(charSequence).build();
                    doc docVar = (doc) po1Var.i;
                    docVar.getClass();
                    udd.P("ScreenRecordControllerTag", "startRecordBroadcast", new Object[0]);
                    ReentrantLock reentrantLock = docVar.X;
                    reentrantLock.lock();
                    try {
                        if (((eoc) docVar.Z.getValue()).a == foc.a) {
                            udd.P("ScreenRecordControllerTag", "startRecordBroadcast already started", new Object[0]);
                        } else {
                            iq1 iq1Var2 = (iq1) docVar.o.getValue();
                            iq1Var2.getClass();
                            iq1.c(iq1Var2, "CALL_RECORDING", null, null, 1, null, null, true, 54);
                            RecordManager recordManagerB = docVar.b();
                            if (recordManagerB != null) {
                                RecordManager.startRecord$default(recordManagerB, startParamsBuild, null, null, 6, null);
                            }
                            reentrantLock.unlock();
                        }
                    } finally {
                        reentrantLock.unlock();
                    }
                } else if (wh1Var instanceof eh1) {
                    callScreen.p0(false);
                } else if (wh1Var instanceof dh1) {
                    callScreen.z0().c.a(((dh1) wh1Var).C);
                } else {
                    boolean z4 = wh1Var instanceof sh1;
                    String str3 = callScreen.w0;
                    if (z4) {
                        oc1.c.P1().b(":call-opponents-list?arg_key_scope_id=".concat(str3), null);
                    } else if (wh1Var instanceof gh1) {
                        hhd.q(callScreen.getContext(), ((gh1) wh1Var).C);
                        if (hhd.y()) {
                            String string = callScreen.getContext().getString(ftb.call_link_share_dialog_share_link_copy);
                            hba hbaVar = new hba(callScreen);
                            hbaVar.i(string);
                            hbaVar.d(new bm1(3, null));
                            hbaVar.c(new pba(0, 0, 3));
                            hbaVar.j();
                        }
                    } else if (wh1Var instanceof oh1) {
                        k77[] k77VarArr = BottomSheetWidget.B0;
                        CallMoreBottomSheet callMoreBottomSheet = new CallMoreBottomSheet(str3, gc1.b, null);
                        callMoreBottomSheet.setTargetController(callScreen);
                        ?? parentController = callScreen;
                        while (parentController.getParentController() != null) {
                            parentController = parentController.getParentController();
                        }
                        ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                        sgc sgcVarS = ygcVar != null ? ygcVar.S() : null;
                        if (sgcVarS != null) {
                            vgc vgcVar = new vgc(callMoreBottomSheet, null, null, null, false, -1);
                            rf0.k(false, vgcVar, true, "BottomSheetWidget");
                            sgcVarS.G(vgcVar);
                        }
                    } else if (wh1Var instanceof lh1) {
                        k77[] k77VarArr2 = BottomSheetWidget.B0;
                        RaiseHandActionBottomSheet raiseHandActionBottomSheet = new RaiseHandActionBottomSheet(str3, ((lh1) wh1Var).C, null);
                        raiseHandActionBottomSheet.setTargetController(callScreen);
                        ?? parentController2 = callScreen;
                        while (parentController2.getParentController() != null) {
                            parentController2 = parentController2.getParentController();
                        }
                        ygc ygcVar2 = parentController2 instanceof ygc ? (ygc) parentController2 : null;
                        sgc sgcVarS2 = ygcVar2 != null ? ygcVar2.S() : null;
                        raiseHandActionBottomSheet.y0(callScreen);
                        if (sgcVarS2 != null) {
                            vgc vgcVar2 = new vgc(raiseHandActionBottomSheet, null, null, null, false, -1);
                            rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                            sgcVarS2.G(vgcVar2);
                        }
                    } else if (wh1Var instanceof nh1) {
                        k77[] k77VarArr3 = BottomSheetWidget.B0;
                        StartRecordBottomSheet startRecordBottomSheet = new StartRecordBottomSheet(str3, null);
                        startRecordBottomSheet.setTargetController(callScreen);
                        ?? parentController3 = callScreen;
                        while (parentController3.getParentController() != null) {
                            parentController3 = parentController3.getParentController();
                        }
                        ygc ygcVar3 = parentController3 instanceof ygc ? (ygc) parentController3 : null;
                        sgc sgcVarS3 = ygcVar3 != null ? ygcVar3.S() : null;
                        startRecordBottomSheet.y0(callScreen);
                        if (sgcVarS3 != null) {
                            vgc vgcVar3 = new vgc(startRecordBottomSheet, null, null, null, false, -1);
                            rf0.k(false, vgcVar3, true, "BottomSheetWidget");
                            sgcVarS3.G(vgcVar3);
                        }
                    } else if (wh1Var instanceof ph1) {
                        k77[] k77VarArr4 = BottomSheetWidget.B0;
                        RecordExitBottomSheet recordExitBottomSheet = new RecordExitBottomSheet(y4c.b, S, i, S);
                        recordExitBottomSheet.setTargetController(callScreen);
                        ?? parentController4 = callScreen;
                        while (parentController4.getParentController() != null) {
                            parentController4 = parentController4.getParentController();
                        }
                        ygc ygcVar4 = parentController4 instanceof ygc ? (ygc) parentController4 : null;
                        sgc sgcVarS4 = ygcVar4 != null ? ygcVar4.S() : null;
                        recordExitBottomSheet.y0(callScreen);
                        if (sgcVarS4 != null) {
                            vgc vgcVar4 = new vgc(recordExitBottomSheet, null, null, null, false, -1);
                            rf0.k(false, vgcVar4, true, "BottomSheetWidget");
                            sgcVarS4.G(vgcVar4);
                        }
                    } else if (wh1Var instanceof hh1) {
                        k77[] k77VarArr5 = BottomSheetWidget.B0;
                        RecordExitBottomSheet recordExitBottomSheet2 = new RecordExitBottomSheet(y4c.a, S, i, S);
                        recordExitBottomSheet2.setTargetController(callScreen);
                        ?? parentController5 = callScreen;
                        while (parentController5.getParentController() != null) {
                            parentController5 = parentController5.getParentController();
                        }
                        ygc ygcVar5 = parentController5 instanceof ygc ? (ygc) parentController5 : null;
                        sgc sgcVarS5 = ygcVar5 != null ? ygcVar5.S() : null;
                        recordExitBottomSheet2.y0(callScreen);
                        if (sgcVarS5 != null) {
                            vgc vgcVar5 = new vgc(recordExitBottomSheet2, null, null, null, false, -1);
                            rf0.k(false, vgcVar5, true, "BottomSheetWidget");
                            sgcVarS5.G(vgcVar5);
                        }
                    } else if (wh1Var instanceof kh1) {
                        k77[] k77VarArr6 = BottomSheetWidget.B0;
                        CallMoreBottomSheet callMoreBottomSheet2 = new CallMoreBottomSheet(str3, gc1.a, null);
                        callMoreBottomSheet2.setTargetController(callScreen);
                        ?? parentController6 = callScreen;
                        while (parentController6.getParentController() != null) {
                            parentController6 = parentController6.getParentController();
                        }
                        ygc ygcVar6 = parentController6 instanceof ygc ? (ygc) parentController6 : null;
                        S = ygcVar6 != null ? ygcVar6.S() : 0;
                        if (S != 0) {
                            vgc vgcVar6 = new vgc(callMoreBottomSheet2, null, null, null, false, -1);
                            rf0.k(false, vgcVar6, true, "BottomSheetWidget");
                            S.G(vgcVar6);
                        }
                    } else {
                        if (!(wh1Var instanceof qh1)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        oc1.c.Z1(((qh1) wh1Var).C, callScreen.getContext().getString(r1a.E1), CallScreen.class.getName());
                    }
                }
            }
        } else if (sg9Var instanceof a34) {
            oc1.c.R1((a34) sg9Var);
        }
        return jue.a;
    }
}
