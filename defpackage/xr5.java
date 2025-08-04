package defpackage;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.ExecutorService;
import one.me.chats.list.folderwidget.section.FolderWidgetsSectionView$1;

/* loaded from: classes.dex */
public final class xr5 extends RecyclerView {
    public final mr5 Z1;

    public xr5(Context context, ExecutorService executorService) {
        super(context, null);
        mr5 mr5Var = new mr5(executorService);
        this.Z1 = mr5Var;
        q6c wr5Var = new wr5();
        setHasFixedSize(true);
        setLayoutManager(new FolderWidgetsSectionView$1(0, false));
        l(wr5Var);
        setAdapter(mr5Var);
        j(new vi2(a24.X(12 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density), 2));
    }

    public final void setListener(vr5 vr5Var) {
        this.Z1.Y = vr5Var;
    }
}
