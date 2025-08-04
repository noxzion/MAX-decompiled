package one.me.sdk.sections;

import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.a24;
import defpackage.caa;
import defpackage.dh4;
import defpackage.g7d;
import defpackage.i41;
import defpackage.jj4;
import defpackage.k77;
import defpackage.khb;
import defpackage.km4;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.pda;
import defpackage.qtc;
import defpackage.t93;
import defpackage.u5g;
import kotlin.Metadata;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/sdk/sections/SectionRecyclerWidget;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "sections-widget_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public abstract class SectionRecyclerWidget extends Widget {
    public static final /* synthetic */ k77[] c;
    public final n0c a;
    public final u5g b;

    static {
        khb khbVar = new khb(SectionRecyclerWidget.class, "recycler", "getRecycler()Landroidx/recyclerview/widget/RecyclerView;", 0);
        m7c.a.getClass();
        c = new k77[]{khbVar};
    }

    public SectionRecyclerWidget() {
        super(null, 0, 3, null);
        this.a = viewBinding(caa.o);
        this.b = new u5g(25, this);
    }

    /* renamed from: l0 */
    public abstract i41 getC0();

    /* renamed from: m0 */
    public abstract g7d getB0();

    public final RecyclerView n0(int i) {
        t93 t93Var = new t93(getB0(), getC0());
        RecyclerView recyclerView = new RecyclerView(getContext(), null);
        recyclerView.setId(caa.o);
        recyclerView.setAdapter(t93Var);
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        float f = 12;
        recyclerView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f), recyclerView.getPaddingTop(), a24.X(f * dh4.c().getDisplayMetrics().density), recyclerView.getPaddingBottom());
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setClipToPadding(false);
        pda pdaVarR = km4.y0.r(recyclerView);
        u5g u5gVar = this.b;
        recyclerView.j(new qtc(pdaVarR, u5gVar, null, 12));
        recyclerView.j(new jj4(u5gVar, i));
        return recyclerView;
    }
}
