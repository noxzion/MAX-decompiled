package defpackage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class hdd extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ idd o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hdd(Object obj, idd iddVar, int i) {
        super(9, obj);
        this.c = i;
        this.o = iddVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        idd iddVar = this.o;
        switch (this.c) {
            case 0:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                iddVar.a(km4.y0.n(iddVar.a).g());
                iddVar.invalidateSelf();
                return;
            case 1:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                float[] fArr = (float[]) obj2;
                iddVar.Z.setFloatValues(Arrays.copyOf(fArr, fArr.length));
                return;
            case 2:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                int iOrdinal = ((gdd) obj2).ordinal();
                if (iOrdinal == 0) {
                    iddVar.Z.setValues(PropertyValuesHolder.ofFloat(iddVar.X, 0.0f, 359.0f));
                    return;
                } else {
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iddVar.Z.setValues(PropertyValuesHolder.ofFloat(iddVar.X, 359.0f, 0.0f));
                    return;
                }
            case 3:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                long jLongValue = ((Number) obj2).longValue();
                ((Number) obj).longValue();
                iddVar.Z.setDuration(jLongValue);
                return;
            case 4:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                float[] fArr2 = (float[]) obj2;
                iddVar.Y.setFloatValues(Arrays.copyOf(fArr2, fArr2.length));
                return;
            case 5:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                long jLongValue2 = ((Number) obj2).longValue();
                ((Number) obj).longValue();
                iddVar.Y.setDuration(jLongValue2);
                return;
            case 6:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                iddVar.invalidateSelf();
                return;
            default:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ((Boolean) obj).getClass();
                if (zBooleanValue) {
                    iddVar.d();
                } else {
                    ObjectAnimator objectAnimator = iddVar.Y;
                    if (objectAnimator.isRunning()) {
                        objectAnimator.cancel();
                    }
                }
                iddVar.invalidateSelf();
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hdd(idd iddVar, int i) {
        this.c = i;
        switch (i) {
            case 2:
                gdd gddVar = gdd.a;
                this.o = iddVar;
                super(9, gddVar);
                break;
            case 3:
                this.o = iddVar;
                super(9, (Object) 8000L);
                break;
            case 4:
            default:
                fdd fddVar = fdd.a;
                this.o = iddVar;
                super(9, fddVar);
                break;
            case 5:
                this.o = iddVar;
                super(9, (Object) 8000L);
                break;
            case 6:
                this.o = iddVar;
                super(9, (Object) null);
                break;
            case 7:
                Boolean bool = Boolean.TRUE;
                this.o = iddVar;
                super(9, bool);
                break;
        }
    }
}
