package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class tha extends EdgeEffect {
    public fnd a;
    public final /* synthetic */ int b;
    public final /* synthetic */ uha c;
    public final /* synthetic */ RecyclerView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tha(int i, uha uhaVar, RecyclerView recyclerView, Context context) {
        super(context);
        this.b = i;
        this.c = uhaVar;
        this.d = recyclerView;
    }

    public final fnd a() {
        fnd fndVar = new fnd(this.d, fnd.q);
        gnd gndVar = new gnd();
        gndVar.i = 0.0f;
        gndVar.a(1.0f);
        gndVar.b(200.0f);
        fndVar.m = gndVar;
        return fndVar;
    }

    public final void b(float f) {
        int i = this.b == 3 ? -1 : 1;
        float f2 = i * r1.a * f * this.c.b;
        RecyclerView recyclerView = this.d;
        recyclerView.setTranslationY(recyclerView.getTranslationY() + f2);
        fnd fndVar = this.a;
        if (fndVar != null) {
            fndVar.b();
        }
    }

    @Override // android.widget.EdgeEffect
    public final boolean draw(Canvas canvas) {
        return false;
    }

    @Override // android.widget.EdgeEffect
    public final boolean isFinished() {
        fnd fndVar = this.a;
        return fndVar == null || !fndVar.f;
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int i) {
        super.onAbsorb(i);
        float f = (this.b == 3 ? -1 : 1) * i * this.c.c;
        fnd fndVar = this.a;
        if (fndVar != null) {
            fndVar.b();
        }
        fnd fndVarA = a();
        fndVarA.a = f;
        fndVarA.g();
        this.a = fndVarA;
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f) {
        super.onPull(f);
        b(f);
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
        super.onRelease();
        if (this.d.getTranslationY() == 0.0f) {
            return;
        }
        fnd fndVarA = a();
        fndVarA.g();
        this.a = fndVarA;
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float f, float f2) {
        super.onPull(f, f2);
        b(f);
    }
}
