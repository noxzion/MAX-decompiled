package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes.dex */
public final class xn implements AdapterView.OnItemClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xn(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        Object item;
        switch (this.a) {
            case 0:
                zn znVar = (zn) this.b;
                znVar.T0.setSelection(i);
                if (znVar.T0.getOnItemClickListener() != null) {
                    znVar.T0.performItemClick(view, i, znVar.Q0.getItemId(i));
                }
                znVar.dismiss();
                break;
            case 1:
                qv7 qv7Var = (qv7) this.b;
                if (i < 0) {
                    xg7 xg7Var = qv7Var.w0;
                    item = !xg7Var.O0.isShowing() ? null : xg7Var.c.getSelectedItem();
                } else {
                    item = qv7Var.getAdapter().getItem(i);
                }
                qv7.b(qv7Var, item);
                AdapterView.OnItemClickListener onItemClickListener = qv7Var.getOnItemClickListener();
                xg7 xg7Var2 = qv7Var.w0;
                if (onItemClickListener != null) {
                    if (view == null || i < 0) {
                        view = xg7Var2.O0.isShowing() ? xg7Var2.c.getSelectedView() : null;
                        i = !xg7Var2.O0.isShowing() ? -1 : xg7Var2.c.getSelectedItemPosition();
                        j = !xg7Var2.O0.isShowing() ? Long.MIN_VALUE : xg7Var2.c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(xg7Var2.c, view, i, j);
                }
                xg7Var2.dismiss();
                break;
            default:
                ((tsc) this.b).onItemClicked(i, 0, null);
                break;
        }
    }
}
