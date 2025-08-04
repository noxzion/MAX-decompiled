package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class qg7 extends BaseAdapter {
    public int a = -1;
    public final /* synthetic */ rg7 b;

    public qg7(rg7 rg7Var) {
        this.b = rg7Var;
        a();
    }

    public final void a() {
        pl8 pl8Var = this.b.c;
        ul8 ul8Var = pl8Var.K0;
        if (ul8Var != null) {
            pl8Var.i();
            ArrayList arrayList = pl8Var.y0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ul8) arrayList.get(i)) == ul8Var) {
                    this.a = i;
                    return;
                }
            }
        }
        this.a = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ul8 getItem(int i) {
        rg7 rg7Var = this.b;
        pl8 pl8Var = rg7Var.c;
        pl8Var.i();
        ArrayList arrayList = pl8Var.y0;
        rg7Var.getClass();
        int i2 = this.a;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ul8) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        rg7 rg7Var = this.b;
        pl8 pl8Var = rg7Var.c;
        pl8Var.i();
        int size = pl8Var.y0.size();
        rg7Var.getClass();
        return this.a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            rg7 rg7Var = this.b;
            view = rg7Var.b.inflate(rg7Var.X, viewGroup, false);
        }
        ((im8) view).d(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
