package defpackage;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

/* loaded from: classes.dex */
public final class dq0 extends zp0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dq0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }

    @Override // defpackage.zp0
    public final void b(View view) {
        int i = this.a;
    }

    @Override // defpackage.zp0
    public final void c(View view, int i) {
        switch (this.a) {
            case 0:
                if (i == 5) {
                    ((fq0) this.b).cancel();
                    break;
                }
                break;
            default:
                if (i == 5) {
                    ((BottomSheetDialogFragment) this.b).m1();
                    break;
                }
                break;
        }
    }
}
