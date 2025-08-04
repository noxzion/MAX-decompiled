package ru.ok.messages.views.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.a24;
import defpackage.db4;
import defpackage.fja;
import defpackage.r7e;
import defpackage.swb;
import defpackage.wce;
import defpackage.yhc;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lru/ok/messages/views/widgets/VideoInfoTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class VideoInfoTextView extends AppCompatTextView {
    public VideoInfoTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
    }

    public VideoInfoTextView(Context context, AttributeSet attributeSet, int i) {
        wce wceVarE;
        super(context, (i & 2) != 0 ? null : attributeSet, 0);
        if (isInEditMode()) {
            wceVarE = db4.e0;
        } else {
            Context context2 = getContext();
            r7e r7eVar = wce.a0;
            wceVarE = fja.E(context2);
        }
        setTextColor(wceVarE.t);
        setTextSize(0, getContext().getResources().getDimensionPixelSize(yhc.c));
        float f = 4;
        float f2 = 2;
        setPadding(a24.X(getContext().getResources().getDisplayMetrics().density * f), a24.X(getContext().getResources().getDisplayMetrics().density * f2), a24.X(getContext().getResources().getDisplayMetrics().density * f), a24.X(f2 * getContext().getResources().getDisplayMetrics().density));
        setIncludeFontPadding(false);
        setCompoundDrawablePadding(a24.X(f * getContext().getResources().getDisplayMetrics().density));
        setGravity(8388627);
        setBackground(swb.L(Integer.valueOf(wceVarE.r), null, null, a24.X(16 * getContext().getResources().getDisplayMetrics().density)));
    }
}
