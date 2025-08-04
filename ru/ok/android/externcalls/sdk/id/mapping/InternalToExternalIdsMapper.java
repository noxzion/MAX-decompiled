package ru.ok.android.externcalls.sdk.id.mapping;

import android.net.Uri;
import android.os.Looper;
import defpackage.b97;
import defpackage.d59;
import defpackage.ez3;
import defpackage.fe1;
import defpackage.ge1;
import defpackage.il;
import defpackage.iw4;
import defpackage.kl;
import defpackage.mj0;
import defpackage.mw9;
import defpackage.nj0;
import defpackage.o23;
import defpackage.q23;
import defpackage.u16;
import defpackage.wj0;
import defpackage.xj0;
import defpackage.xwb;
import defpackage.yzd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.android.externcalls.sdk.api.ExternalIdsResponse;
import ru.ok.android.externcalls.sdk.api.retry.RetryKt;
import ru.ok.android.externcalls.sdk.id.ParticipantId;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\b\u0000\u0018\u0000 &2\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0001:\u0001&B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u00110\u00102\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u00112\u0010\u0010\u0016\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\u001a\u0010\u001b\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ5\u0010!\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\b\u0012\u00060\u0004j\u0002`\u00050 2\u0010\u0010\u001f\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\u000eH\u0016¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%¨\u0006'"}, d2 = {"Lru/ok/android/externcalls/sdk/id/mapping/InternalToExternalIdsMapper;", "Lru/ok/android/externcalls/sdk/id/mapping/IdsMapper;", "Lge1;", "Lru/ok/android/externcalls/sdk/id/InternalId;", "Lru/ok/android/externcalls/sdk/id/ParticipantId;", "Lru/ok/android/externcalls/sdk/id/ExternalId;", "Lmw9;", "okApi", "Lfe1;", "callParams", "Lxwb;", "logger", "<init>", "(Lmw9;Lfe1;Lxwb;)V", "", "resolutionCandidates", "", "Lnj0;", "Lru/ok/android/externcalls/sdk/api/ExternalIdsResponse;", "kotlin.jvm.PlatformType", "getBatchedExternalsRequest", "(Ljava/util/Collection;)Ljava/util/List;", "candidates", "getResolveExternalRequestForCandidates", "(Ljava/util/List;)Lnj0;", "response", "", "idsMap", "Ljue;", "applyExternals", "(Lru/ok/android/externcalls/sdk/api/ExternalIdsResponse;Ljava/util/Map;)V", "from", "", "map", "(Ljava/util/Collection;)Ljava/util/Map;", "Lmw9;", "Lfe1;", "Lxwb;", "Companion", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class InternalToExternalIdsMapper implements IdsMapper<ge1, ParticipantId> {
    private static final int MAX_RESOLUTION_CANDIDATES_PER_REQUEST = 200;
    private final fe1 callParams;
    private final xwb logger;
    private final mw9 okApi;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lge1;", "Lru/ok/android/externcalls/sdk/id/InternalId;", "it", "", "invoke", "(Lge1;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: ru.ok.android.externcalls.sdk.id.mapping.InternalToExternalIdsMapper$getResolveExternalRequestForCandidates$1, reason: invalid class name */
    public static final class AnonymousClass1 extends b97 implements u16 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.u16
        public final CharSequence invoke(ge1 ge1Var) {
            return String.valueOf(ge1Var.a);
        }
    }

    public InternalToExternalIdsMapper(mw9 mw9Var, fe1 fe1Var, xwb xwbVar) {
        this.okApi = mw9Var;
        this.callParams = fe1Var;
        this.logger = xwbVar;
    }

    private final void applyExternals(ExternalIdsResponse response, Map<ge1, ParticipantId> idsMap) {
        if (response == null) {
            return;
        }
        Map<ge1, ParticipantId> mapping = response.getMapping();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<ge1, ParticipantId> entry : mapping.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        idsMap.putAll(linkedHashMap);
    }

    private final List<nj0> getBatchedExternalsRequest(Collection<ge1> resolutionCandidates) {
        ArrayList arrayListX0 = o23.x0(resolutionCandidates, 200, 200);
        ArrayList arrayList = new ArrayList(q23.H(arrayListX0, 10));
        Iterator it = arrayListX0.iterator();
        while (it.hasNext()) {
            arrayList.add(getResolveExternalRequestForCandidates((List) it.next()));
        }
        return arrayList;
    }

    private final nj0 getResolveExternalRequestForCandidates(List<ge1> candidates) {
        mj0 mj0VarR = ez3.R("vchat.getExternalIdsByOkIds");
        mj0VarR.b = kl.c;
        mj0VarR.c.a(new yzd(ApiProtocol.PARAM_UIDS, o23.c0(candidates, ",", null, null, AnonymousClass1.INSTANCE, 30)));
        return mj0VarR.a(ExternalIdsResponse.INSTANCE);
    }

    @Override // ru.ok.android.externcalls.sdk.id.mapping.IdsMapper
    public Map<ge1, ParticipantId> map(Collection<? extends ge1> from) {
        boolean z = d59.a;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Background thread expected");
        }
        if (from.isEmpty()) {
            return iw4.a;
        }
        List<nj0> batchedExternalsRequest = getBatchedExternalsRequest(from);
        Uri uri = wj0.X;
        ArrayList arrayList = new ArrayList();
        for (nj0 nj0Var : batchedExternalsRequest) {
            arrayList.add(new il(nj0Var, nj0Var));
        }
        xj0 xj0Var = (xj0) RetryKt.retryApiCallForFastWorkRequired(this.okApi.c().a(new wj0(null, (il[]) arrayList.toArray(new il[0]), 0)), this.callParams.B.h, this.logger).e();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<nj0> it = batchedExternalsRequest.iterator();
        while (it.hasNext()) {
            applyExternals((ExternalIdsResponse) xj0Var.a(it.next()), linkedHashMap);
        }
        return linkedHashMap;
    }
}
