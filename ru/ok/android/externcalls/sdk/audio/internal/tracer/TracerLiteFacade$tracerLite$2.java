package ru.ok.android.externcalls.sdk.audio.internal.tracer;

import android.content.Context;
import defpackage.b97;
import defpackage.f2b;
import defpackage.jue;
import defpackage.s16;
import defpackage.u16;
import defpackage.wgd;
import defpackage.xne;
import defpackage.zne;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.audio.BuildConfig;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lzne;", "invoke", "()Lzne;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class TracerLiteFacade$tracerLite$2 extends b97 implements s16 {
    final /* synthetic */ Context $context;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lxne;", "Ljue;", "invoke", "(Lxne;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: ru.ok.android.externcalls.sdk.audio.internal.tracer.TracerLiteFacade$tracerLite$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends b97 implements u16 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.u16
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((xne) obj);
            return jue.a;
        }

        public final void invoke(xne xneVar) {
            xneVar.getClass();
            xneVar.b = new wgd("xrRYkU895jUPp2YZo1sxmtFadnlX1oHyouadIxpNzAp");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TracerLiteFacade$tracerLite$2(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // defpackage.s16
    public final zne invoke() {
        Context applicationContext = this.$context.getApplicationContext();
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        xne xneVar = new xne();
        anonymousClass1.invoke((Object) xneVar);
        zne zneVar = new zne(applicationContext, BuildConfig.LIBRARY_PACKAGE_NAME, new f2b(xneVar));
        zneVar.b(TracerLiteFacade.KEY_AUDIOMANAGER_VERSION, BuildConfig.SDK_VERSION);
        return zneVar;
    }
}
