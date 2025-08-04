package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import ru.ok.messages.settings.FrgBaseSettings;
import ru.ok.messages.settings.view.BrightnessSeekBar;

/* loaded from: classes2.dex */
public final class sq0 extends b7c {
    public final BrightnessSeekBar J0;
    public e4d K0;
    public boolean L0;

    public sq0(View view, FrgBaseSettings frgBaseSettings) {
        super(view);
        BrightnessSeekBar brightnessSeekBar = (BrightnessSeekBar) view.findViewById(yqb.row_setting_brightness__seek_bar);
        this.J0 = brightnessSeekBar;
        brightnessSeekBar.setMax(100);
        brightnessSeekBar.setOnSeekBarChangeListener(new rq0(this, frgBaseSettings));
        Context context = view.getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        js.D(brightnessSeekBar.getProgressDrawable(), wceVarE.k);
        js.D(brightnessSeekBar.getThumb(), wceVarE.k);
        view.findViewById(yqb.row_setting__separator).setBackgroundColor(wceVarE.H);
        ImageView imageView = (ImageView) view.findViewById(yqb.row_setting_brightness__iv_brigthness_low);
        int i = wceVarE.F;
        imageView.setColorFilter(i);
        ((ImageView) view.findViewById(yqb.row_setting_brightness__iv_brigthness_high)).setColorFilter(i);
    }
}
