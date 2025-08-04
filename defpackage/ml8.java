package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ml8 extends BaseAdapter {
    public final LayoutInflater X;
    public final int Y;
    public final pl8 a;
    public int b = -1;
    public boolean c;
    public final boolean o;

    public ml8(pl8 pl8Var, LayoutInflater layoutInflater, boolean z, int i) {
        this.o = z;
        this.X = layoutInflater;
        this.a = pl8Var;
        this.Y = i;
        a();
    }

    public final void a() {
        pl8 pl8Var = this.a;
        ul8 ul8Var = pl8Var.K0;
        if (ul8Var != null) {
            pl8Var.i();
            ArrayList arrayList = pl8Var.y0;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((ul8) arrayList.get(i)) == ul8Var) {
                    this.b = i;
                    return;
                }
            }
        }
        this.b = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ul8 getItem(int i) {
        ArrayList arrayListL;
        boolean z = this.o;
        pl8 pl8Var = this.a;
        if (z) {
            pl8Var.i();
            arrayListL = pl8Var.y0;
        } else {
            arrayListL = pl8Var.l();
        }
        int i2 = this.b;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (ul8) arrayListL.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z = this.o;
        pl8 pl8Var = this.a;
        if (z) {
            pl8Var.i();
            arrayListL = pl8Var.y0;
        } else {
            arrayListL = pl8Var.l();
        }
        return this.b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.X.inflate(this.Y, viewGroup, false);
        }
        int i2 = getItem(i).b;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).b : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.a.m() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        im8 im8Var = (im8) view;
        if (this.c) {
            listMenuItemView.setForceShowIcon(true);
        }
        im8Var.d(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
