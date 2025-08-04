package defpackage;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* loaded from: classes.dex */
public final class cx3 extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cx3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.a) {
            case 0:
                dx3 dx3Var = (dx3) this.b;
                dx3Var.a = true;
                dx3Var.notifyDataSetChanged();
                break;
            case 1:
                xg7 xg7Var = (xg7) this.b;
                if (xg7Var.O0.isShowing()) {
                    xg7Var.g();
                    break;
                }
                break;
            case 2:
                ((TabLayout) this.b).j();
                break;
            default:
                ((ViewPager) this.b).f();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.a) {
            case 0:
                dx3 dx3Var = (dx3) this.b;
                dx3Var.a = false;
                dx3Var.notifyDataSetInvalidated();
                break;
            case 1:
                ((xg7) this.b).dismiss();
                break;
            case 2:
                ((TabLayout) this.b).j();
                break;
            default:
                ((ViewPager) this.b).f();
                break;
        }
    }
}
