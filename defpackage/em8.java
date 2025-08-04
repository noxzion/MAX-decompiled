package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;

/* loaded from: classes.dex */
public final class em8 extends yo4 {
    public final int E0;
    public final int F0;
    public tl8 G0;
    public ul8 H0;

    public em8(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.E0 = 21;
            this.F0 = 22;
        } else {
            this.E0 = 22;
            this.F0 = 21;
        }
    }

    @Override // defpackage.yo4, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        ml8 ml8Var;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.G0 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                ml8Var = (ml8) headerViewListAdapter.getWrappedAdapter();
            } else {
                ml8Var = (ml8) adapter;
                headersCount = 0;
            }
            ul8 ul8VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= ml8Var.getCount()) ? null : ml8Var.getItem(i);
            ul8 ul8Var = this.H0;
            if (ul8Var != ul8VarB) {
                pl8 pl8Var = ml8Var.a;
                if (ul8Var != null) {
                    this.G0.e(pl8Var, ul8Var);
                }
                this.H0 = ul8VarB;
                if (ul8VarB != null) {
                    this.G0.x(pl8Var, ul8VarB);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.E0) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.F0) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (ml8) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (ml8) adapter).a.c(false);
        return true;
    }

    public void setHoverListener(tl8 tl8Var) {
        this.G0 = tl8Var;
    }

    @Override // defpackage.yo4, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
