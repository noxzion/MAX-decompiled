package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class ds5 extends jgd implements h27 {
    public final u16 X;
    public final k26 Y;
    public final za6 Z;

    public ds5(ExecutorService executorService, f fVar, ps0 ps0Var, za6 za6Var) {
        super(executorService);
        this.X = fVar;
        this.Y = ps0Var;
        this.Z = za6Var;
    }

    @Override // defpackage.jgd, defpackage.f6c
    /* renamed from: J, reason: merged with bridge method [inline-methods] */
    public final void r(zye zyeVar, int i) {
        xye xyeVar = (xye) ((pg7) C(i));
        View view = zyeVar.a;
        yye yyeVar = (yye) view;
        yyeVar.setType(xyeVar.b);
        mge mgeVar = xyeVar.c;
        mgeVar.getClass();
        CharSequence charSequenceB = mgeVar.b(view.getContext().getResources());
        if (charSequenceB == null) {
            charSequenceB = "";
        }
        yyeVar.setTitle(charSequenceB);
        zyeVar.J0 = this.Z;
        wye wyeVar = wye.a;
        wye wyeVar2 = xyeVar.b;
        if (wyeVar2 == wyeVar) {
            ((yye) view).setOnClickListener(null);
        } else {
            a24.Z(view, 300L, new hr5(this.X, xyeVar, 1));
        }
        if (wyeVar2 == wye.b) {
            yye yyeVar2 = (yye) view;
            yyeVar2.setOnDragIconTouchListener(new bk(20, zyeVar));
            yyeVar2.setActionMenuIconClickListener(new to1(this.Y, xyeVar, zyeVar, 14));
        }
    }

    @Override // defpackage.h27
    public final void V(int i, int i2) {
        boolean z = ((xye) ((pg7) C(i2))).b == wye.b;
        boolean z2 = i2 <= 0 || i2 >= j();
        if (!z || z2) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.o.f);
        Object obj = arrayList.get(i);
        arrayList.remove(i);
        arrayList.add(i2, obj);
        F(arrayList, new wg1(this, i, i2, arrayList));
    }

    @Override // defpackage.jgd, defpackage.f6c
    public final int l(int i) {
        int iOrdinal = ((xye) ((pg7) C(i))).b.ordinal();
        if (iOrdinal == 0) {
            return d5a.h;
        }
        if (iOrdinal == 1) {
            return d5a.p;
        }
        if (iOrdinal == 2) {
            return d5a.i;
        }
        if (iOrdinal == 3) {
            return d5a.l;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // defpackage.f6c
    public final b7c t(ViewGroup viewGroup, int i) {
        wye wyeVar;
        if (i == d5a.h) {
            wyeVar = wye.a;
        } else if (i == d5a.p) {
            wyeVar = wye.b;
        } else if (i == d5a.i) {
            wyeVar = wye.c;
        } else {
            if (i != d5a.l) {
                throw new IllegalStateException(wn6.h(i, "Unknown viewtype in "));
            }
            wyeVar = wye.o;
        }
        return new zye(new yye(wyeVar, viewGroup.getContext()));
    }
}
