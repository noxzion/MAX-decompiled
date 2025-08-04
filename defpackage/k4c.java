package defpackage;

import android.animation.AnimatorSet;
import android.view.MotionEvent;
import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class k4c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ RecordControlsWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Y = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        k4c k4cVar = (k4c) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        k4cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k4c k4cVar = new k4c(continuation, this.Y);
        k4cVar.X = obj;
        return k4cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        AnimatorSet animatorSet;
        wia wiaVar;
        wx3.H(obj);
        MotionEvent motionEvent = (MotionEvent) this.X;
        k77[] k77VarArr = RecordControlsWidget.m1;
        RecordControlsWidget recordControlsWidget = this.Y;
        p3c p3cVar = (p3c) recordControlsWidget.L0().B0.a.getValue();
        if (recordControlsWidget.t0().getX() != 0.0f && !(p3cVar instanceof o3c) && (((animatorSet = recordControlsWidget.h1) == null || !animatorSet.isRunning()) && (wiaVar = recordControlsWidget.Z0) != null)) {
            Float f = (Float) wiaVar.a;
            Float f2 = (Float) wiaVar.b;
            if (motionEvent.getAction() == 2 && f != null && f2 != null) {
                float rawX = motionEvent.getRawX() - (recordControlsWidget.t0().getWidth() / 2);
                float y = motionEvent.getY() - (recordControlsWidget.t0().getWidth() / 2);
                double degrees = Math.toDegrees((float) Math.atan2(-(y - f2.floatValue()), rawX - f.floatValue()));
                if (degrees < 0.0d) {
                    degrees += 360;
                }
                int iW = a24.W(Math.ceil(degrees));
                fz6 fz6Var = RecordControlsWidget.n1;
                if (fz6Var.a <= iW && iW <= fz6Var.b) {
                    recordControlsWidget.b1 = 0.0f;
                    if (gwf.i((y - f2.floatValue()) / ((f2.floatValue() - a24.X(40 * dh4.c().getDisplayMetrics().density)) - f2.floatValue()), 0.0f, 1.0f) * 100.0f >= 100.0f) {
                        grd grdVar = recordControlsWidget.L0().A0;
                        p3c p3cVar2 = (p3c) grdVar.getValue();
                        if (p3cVar2 instanceof n3c) {
                            grdVar.m(null, new n3c(((n3c) p3cVar2).a, true));
                        }
                        View view = recordControlsWidget.getView();
                        if (view != null) {
                            lp.K(view, ie6.CONFIRM);
                        }
                    } else {
                        if (f2.floatValue() - y > a24.X(1 * dh4.c().getDisplayMetrics().density)) {
                            AnimatorSet animatorSet2 = recordControlsWidget.j1;
                            if (animatorSet2 != null) {
                                animatorSet2.cancel();
                            }
                        } else {
                            AnimatorSet animatorSet3 = recordControlsWidget.j1;
                            if (animatorSet3 != null) {
                                animatorSet3.start();
                            }
                        }
                        fnd fndVar = recordControlsWidget.d1;
                        if (fndVar != null) {
                            fndVar.b();
                        }
                        View viewB0 = recordControlsWidget.B0();
                        wia wiaVar2 = recordControlsWidget.a1;
                        viewB0.setTranslationX(wiaVar2 != null ? ((Number) wiaVar2.a).floatValue() : 0.0f);
                        View viewB02 = recordControlsWidget.B0();
                        wia wiaVar3 = recordControlsWidget.a1;
                        viewB02.setTranslationY(recordControlsWidget.t0().getTranslationY() + (wiaVar3 != null ? ((Number) wiaVar3.b).floatValue() : 0.0f));
                        recordControlsWidget.t0().setX(f.floatValue());
                        recordControlsWidget.t0().setY(y);
                    }
                } else {
                    fz6 fz6Var2 = RecordControlsWidget.o1;
                    if (fz6Var2.a <= iW && iW <= fz6Var2.b) {
                        wia wiaVar4 = recordControlsWidget.Z0;
                        float fFloatValue = wiaVar4 != null ? ((Number) wiaVar4.a).floatValue() : 0.0f;
                        float f3 = 40;
                        float fI = gwf.i((rawX - (fFloatValue - a24.X(dh4.c().getDisplayMetrics().density * f3))) / ((fFloatValue - a24.X(90 * dh4.c().getDisplayMetrics().density)) - fFloatValue), 0.0f, 1.0f) * 100.0f;
                        recordControlsWidget.b1 = fI;
                        if (fI >= 100.0f) {
                            y3c y3cVarL0 = recordControlsWidget.L0();
                            y3cVarL0.B();
                            y3cVarL0.A0.m(null, new o3c(1, false, true));
                        } else {
                            if (fFloatValue - rawX > a24.X(1 * dh4.c().getDisplayMetrics().density)) {
                                AnimatorSet animatorSet4 = recordControlsWidget.i1;
                                if (animatorSet4 != null) {
                                    animatorSet4.cancel();
                                }
                                AnimatorSet animatorSet5 = recordControlsWidget.j1;
                                if (animatorSet5 != null) {
                                    animatorSet5.cancel();
                                }
                            } else {
                                AnimatorSet animatorSet6 = recordControlsWidget.i1;
                                if (animatorSet6 != null) {
                                    animatorSet6.start();
                                }
                                AnimatorSet animatorSet7 = recordControlsWidget.j1;
                                if (animatorSet7 != null) {
                                    animatorSet7.start();
                                }
                            }
                            float f4 = 84;
                            float fP = (((recordControlsWidget.b1 / 100.0f) * me4.p(f4, dh4.c().getDisplayMetrics().density, a24.X(36 * dh4.c().getDisplayMetrics().density))) + a24.X(dh4.c().getDisplayMetrics().density * f4)) / a24.X(f4 * dh4.c().getDisplayMetrics().density);
                            recordControlsWidget.t0().setScaleX(fP);
                            recordControlsWidget.t0().setScaleY(fP);
                            fnd fndVar2 = recordControlsWidget.d1;
                            if (fndVar2 != null) {
                                fndVar2.a(motionEvent.getRawX() + (-recordControlsWidget.I0().getWidth()) + (a24.X(dh4.c().getDisplayMetrics().density * f3) / 2));
                            }
                            View viewB03 = recordControlsWidget.B0();
                            wia wiaVar5 = recordControlsWidget.a1;
                            viewB03.setTranslationY(wiaVar5 != null ? ((Number) wiaVar5.b).floatValue() : 0.0f);
                            float fX = fFloatValue - a24.X(20 * dh4.c().getDisplayMetrics().density);
                            float fI2 = gwf.i((rawX - fX) / ((fFloatValue - a24.X(f3 * dh4.c().getDisplayMetrics().density)) - fX), 0.0f, 1.0f);
                            recordControlsWidget.v0().setAlpha(1.0f - fI2);
                            recordControlsWidget.v0().setTranslationX(a24.X((-20) * dh4.c().getDisplayMetrics().density) * fI2);
                            recordControlsWidget.t0().setX(rawX);
                            recordControlsWidget.t0().setY(f2.floatValue());
                        }
                    }
                }
            }
        }
        return jue.a;
    }
}
