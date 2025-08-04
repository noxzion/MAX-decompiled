package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.CameraControl$OperationCanceledException;
import com.my.tracker.obfuscated.t;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;

/* loaded from: classes.dex */
public final /* synthetic */ class wo5 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ wo5(Object obj, Object obj2, Object obj3, long j, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.X = obj3;
        this.b = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v15, types: [vo5, yq1] */
    @Override // java.lang.Runnable
    public final void run() {
        Rational rational;
        final long jA;
        switch (this.a) {
            case 0:
                final bp5 bp5Var = (bp5) this.c;
                sn1 sn1Var = (sn1) this.o;
                ws4 ws4Var = (ws4) this.X;
                long j = this.b;
                if (!bp5Var.d) {
                    sn1Var.d(new CameraControl$OperationCanceledException("Camera is not active."));
                    return;
                }
                Rect rectF = ((uvf) bp5Var.a.i.Y).f();
                if (bp5Var.e != null) {
                    rational = bp5Var.e;
                } else {
                    Rect rectF2 = ((uvf) bp5Var.a.i.Y).f();
                    rational = new Rational(rectF2.width(), rectF2.height());
                }
                List list = (List) ws4Var.b;
                Integer num = (Integer) bp5Var.a.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
                List listC = bp5Var.c(list, num == null ? 0 : num.intValue(), rational, rectF, 1);
                List list2 = (List) ws4Var.c;
                Integer num2 = (Integer) bp5Var.a.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
                List listC2 = bp5Var.c(list2, num2 == null ? 0 : num2.intValue(), rational, rectF, 2);
                List list3 = (List) ws4Var.o;
                Integer num3 = (Integer) bp5Var.a.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
                List listC3 = bp5Var.c(list3, num3 == null ? 0 : num3.intValue(), rational, rectF, 4);
                if (listC.isEmpty() && listC2.isEmpty() && listC3.isEmpty()) {
                    sn1Var.d(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
                    return;
                }
                ((HashSet) bp5Var.a.b.b).remove(bp5Var.o);
                sn1 sn1Var2 = bp5Var.t;
                if (sn1Var2 != null) {
                    sn1Var2.d(new CameraControl$OperationCanceledException("Cancelled by another startFocusAndMetering()"));
                    bp5Var.t = null;
                }
                ((HashSet) bp5Var.a.b.b).remove(bp5Var.p);
                sn1 sn1Var3 = bp5Var.u;
                if (sn1Var3 != null) {
                    sn1Var3.d(new CameraControl$OperationCanceledException("Cancelled by another startFocusAndMetering()"));
                    bp5Var.u = null;
                }
                ScheduledFuture scheduledFuture = bp5Var.i;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    bp5Var.i = null;
                }
                bp5Var.t = sn1Var;
                MeteringRectangle[] meteringRectangleArr = bp5.x;
                MeteringRectangle[] meteringRectangleArr2 = (MeteringRectangle[]) listC.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr3 = (MeteringRectangle[]) listC2.toArray(meteringRectangleArr);
                MeteringRectangle[] meteringRectangleArr4 = (MeteringRectangle[]) listC3.toArray(meteringRectangleArr);
                vo5 vo5Var = bp5Var.o;
                zq1 zq1Var = bp5Var.a;
                ((HashSet) zq1Var.b.b).remove(vo5Var);
                ScheduledFuture scheduledFuture2 = bp5Var.i;
                if (scheduledFuture2 != null) {
                    scheduledFuture2.cancel(true);
                    bp5Var.i = null;
                }
                ScheduledFuture scheduledFuture3 = bp5Var.j;
                if (scheduledFuture3 != null) {
                    scheduledFuture3.cancel(true);
                    bp5Var.j = null;
                }
                bp5Var.q = meteringRectangleArr2;
                bp5Var.r = meteringRectangleArr3;
                bp5Var.s = meteringRectangleArr4;
                if (meteringRectangleArr2.length > 0) {
                    bp5Var.g = true;
                    bp5Var.l = false;
                    bp5Var.m = false;
                    jA = zq1Var.A();
                    bp5Var.e(true);
                } else {
                    bp5Var.g = false;
                    bp5Var.l = true;
                    bp5Var.m = false;
                    jA = zq1Var.A();
                }
                bp5Var.h = 0;
                final boolean z = zq1Var.u(1) == 1;
                ?? r15 = new yq1() { // from class: vo5
                    @Override // defpackage.yq1
                    public final boolean a(TotalCaptureResult totalCaptureResult) {
                        bp5 bp5Var2 = bp5Var;
                        bp5Var2.getClass();
                        Integer num4 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
                        if (bp5Var2.q.length > 0) {
                            if (!z || num4 == null) {
                                bp5Var2.m = true;
                                bp5Var2.l = true;
                            } else if (bp5Var2.h.intValue() == 3) {
                                if (num4.intValue() == 4) {
                                    bp5Var2.m = true;
                                    bp5Var2.l = true;
                                } else if (num4.intValue() == 5) {
                                    bp5Var2.m = false;
                                    bp5Var2.l = true;
                                }
                            }
                        }
                        if (!bp5Var2.l || !zq1.x(totalCaptureResult, jA)) {
                            if (bp5Var2.h.equals(num4) || num4 == null) {
                                return false;
                            }
                            bp5Var2.h = num4;
                            return false;
                        }
                        boolean z2 = bp5Var2.m;
                        ScheduledFuture scheduledFuture4 = bp5Var2.j;
                        if (scheduledFuture4 != null) {
                            scheduledFuture4.cancel(true);
                            bp5Var2.j = null;
                        }
                        sn1 sn1Var4 = bp5Var2.t;
                        if (sn1Var4 != null) {
                            sn1Var4.b(new cp5(z2));
                            bp5Var2.t = null;
                        }
                        return true;
                    }
                };
                bp5Var.o = r15;
                zq1Var.p(r15);
                long j2 = bp5Var.k + 1;
                bp5Var.k = j2;
                yo5 yo5Var = new yo5(0, j2, bp5Var);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                ScheduledExecutorService scheduledExecutorService = bp5Var.c;
                bp5Var.j = scheduledExecutorService.schedule(yo5Var, j, timeUnit);
                long j3 = ws4Var.a;
                if (j3 > 0) {
                    bp5Var.i = scheduledExecutorService.schedule(new yo5(1, j2, bp5Var), j3, timeUnit);
                    return;
                }
                return;
            case 1:
                stf stfVar = (stf) this.c;
                ge1 ge1Var = (ge1) this.o;
                Size size = (Size) this.X;
                long j4 = this.b;
                synchronized (stfVar) {
                    if (((LinkedHashSet) stfVar.o).contains(ge1Var)) {
                        return;
                    }
                    Long l = (Long) ((LinkedHashMap) stfVar.c).get(ge1Var);
                    if (l != null) {
                        de.a().b(new v82(stfVar, j4 - l.longValue(), ju7.T(new wia("width", EventItemValueKt.toEventItemValue(size.getWidth())), new wia("height", EventItemValueKt.toEventItemValue(size.getHeight()))), 5));
                        ((LinkedHashMap) stfVar.c).remove(ge1Var);
                        ((LinkedHashSet) stfVar.o).add(ge1Var);
                    }
                    return;
                }
            default:
                ((t) this.c).a((String) this.o, (String) this.X, this.b);
                return;
        }
    }
}
