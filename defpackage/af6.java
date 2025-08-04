package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.style.RelativeSizeSpan;

/* loaded from: classes2.dex */
public final class af6 extends RelativeSizeSpan implements uu7, Parcelable {
    public static final Parcelable.Creator<af6> CREATOR = new ze6(0);
    public final float a;
    public final int b;

    public /* synthetic */ af6() {
        this(1.3f);
    }

    @Override // defpackage.qt3
    public final qt3 copy() {
        return new af6(this.a);
    }

    @Override // defpackage.uu7
    public final int getType() {
        return this.b;
    }

    @Override // android.text.style.RelativeSizeSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setFakeBoldText(true);
    }

    @Override // android.text.style.RelativeSizeSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        super.updateMeasureState(textPaint);
        textPaint.setFakeBoldText(true);
    }

    @Override // android.text.style.RelativeSizeSpan, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(this.a);
    }

    public af6(float f) {
        super(f);
        this.a = f;
        this.b = 8;
    }
}
