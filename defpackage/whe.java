package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;

/* loaded from: classes2.dex */
public final class whe extends CharacterStyle implements UpdateAppearance, mhe {
    public final u16 a;
    public int b;

    public whe(pda pdaVar, u16 u16Var) {
        this.a = u16Var;
        this.b = ((Number) u16Var.invoke(pdaVar)).intValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof whe) && this.b == ((whe) obj).b;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.b) * 31) + whe.class.hashCode();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b = ((Number) this.a.invoke(pdaVar)).intValue();
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            textPaint.setColor(this.b);
        }
    }
}
