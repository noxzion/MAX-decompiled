package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class fzb implements pg7 {
    public final int X = thc.b;
    public final long Y;
    public final long a;
    public final ryb b;
    public final Drawable c;
    public final boolean o;

    public fzb(long j, ryb rybVar, Drawable drawable, boolean z) {
        this.a = j;
        this.b = rybVar;
        this.c = drawable;
        this.o = z;
        this.Y = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fzb)) {
            return false;
        }
        fzb fzbVar = (fzb) obj;
        return this.a == fzbVar.a && hhd.f(this.b, fzbVar.b) && hhd.f(this.c, fzbVar.c) && this.o == fzbVar.o;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.Y;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        Drawable drawable = this.c;
        return Boolean.hashCode(this.o) + ((iHashCode + (drawable == null ? 0 : drawable.hashCode())) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.X;
    }

    public final String toString() {
        return "ReactionModel(animojiId=" + this.a + ", reaction=" + ((Object) this.b) + ", reactionDrawable=" + this.c + ", selected=" + this.o + ")";
    }
}
