package ru.ok.android.externcalls.analytics.config;

import defpackage.b97;
import defpackage.s16;
import defpackage.x54;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lru/ok/android/externcalls/analytics/config/EventMetaParamsConfig;", "", "Lkotlin/Function0;", "", "appName", "<init>", "(Ls16;)V", "Ls16;", "getAppName", "()Ls16;", "calls-sdk-analytics_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class EventMetaParamsConfig {
    private final s16 appName;

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    /* renamed from: ru.ok.android.externcalls.analytics.config.EventMetaParamsConfig$1, reason: invalid class name */
    public static final class AnonymousClass1 extends b97 implements s16 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        @Override // defpackage.s16
        public final Void invoke() {
            return null;
        }
    }

    public EventMetaParamsConfig() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final s16 getAppName() {
        return this.appName;
    }

    public EventMetaParamsConfig(s16 s16Var) {
        this.appName = s16Var;
    }

    public /* synthetic */ EventMetaParamsConfig(s16 s16Var, int i, x54 x54Var) {
        this((i & 1) != 0 ? AnonymousClass1.INSTANCE : s16Var);
    }
}
