package ru.ok.android.externcalls.sdk.sessionroom.internal.command;

import defpackage.b97;
import defpackage.f9c;
import defpackage.g7e;
import defpackage.ge1;
import defpackage.jue;
import defpackage.mfd;
import defpackage.ps;
import defpackage.pve;
import defpackage.q23;
import defpackage.qve;
import defpackage.r2d;
import defpackage.r7;
import defpackage.rve;
import defpackage.s16;
import defpackage.u16;
import defpackage.v2d;
import defpackage.w2d;
import defpackage.x66;
import defpackage.x87;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.sessionroom.admin.AssignParticipantsToRoomsParams;
import ru.ok.android.externcalls.sdk.sessionroom.admin.MoveParticipantParams;
import ru.ok.android.externcalls.sdk.sessionroom.internal.participant.SessionRoomParticipantsDataProviderImpl;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.externcalls.sdk.signaling.SignalingProviderKt;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJg\u0010\u0014\u001a\u00020\u00132\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u000e\u0012\f\u0012\b\u0012\u00060\fj\u0002`\r0\u000b0\t2\u001c\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u000e\u0012\f\u0012\b\u0012\u00060\fj\u0002`\r0\u000b0\t2\u001a\u0010\u0012\u001a\u0016\u0012\b\u0012\u00060\fj\u0002`\r\u0012\b\u0012\u00060\u0010j\u0002`\u00110\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J=\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ=\u0010!\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020 2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010\"J=\u0010$\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020#2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0004\b$\u0010%J=\u0010&\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00132\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0004\b&\u0010'J=\u0010)\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020(2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0004\b)\u0010*J=\u0010,\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020+2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001bH\u0016¢\u0006\u0004\b,\u0010-R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010.R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010/¨\u00060"}, d2 = {"Lru/ok/android/externcalls/sdk/sessionroom/internal/command/SessionRoomAdminCommandExecutorImpl;", "Lru/ok/android/externcalls/sdk/sessionroom/internal/command/SessionRoomCommandExecutorBase;", "Lru/ok/android/externcalls/sdk/sessionroom/internal/command/SessionRoomAdminCommandExecutor;", "Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;", "signalingProvider", "Lru/ok/android/externcalls/sdk/sessionroom/internal/participant/SessionRoomParticipantsDataProviderImpl;", "participantDataProvider", "<init>", "(Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;Lru/ok/android/externcalls/sdk/sessionroom/internal/participant/SessionRoomParticipantsDataProviderImpl;)V", "", "Lv2d;", "", "Lru/ok/android/externcalls/sdk/id/ParticipantId;", "Lru/ok/android/externcalls/sdk/id/ExternalId;", "addToRooms", "removeFromRooms", "Lge1;", "Lru/ok/android/externcalls/sdk/id/InternalId;", "externalToInternalIdsMap", "Lrve;", "buildUpdateRoomsParams", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Lrve;", "Lr7;", "params", "Lkotlin/Function0;", "Ljue;", "onSuccess", "Lkotlin/Function1;", "", "onError", "activateRooms", "(Lr7;Ls16;Lu16;)V", "Lf9c;", "removeRooms", "(Lf9c;Ls16;Lu16;)V", "Lg7e;", "switchRoom", "(Lg7e;Ls16;Lu16;)V", "updateRooms", "(Lrve;Ls16;Lu16;)V", "Lru/ok/android/externcalls/sdk/sessionroom/admin/AssignParticipantsToRoomsParams;", "assignParticipantsToRooms", "(Lru/ok/android/externcalls/sdk/sessionroom/admin/AssignParticipantsToRoomsParams;Ls16;Lu16;)V", "Lru/ok/android/externcalls/sdk/sessionroom/admin/MoveParticipantParams;", "moveParticipant", "(Lru/ok/android/externcalls/sdk/sessionroom/admin/MoveParticipantParams;Ls16;Lu16;)V", "Lru/ok/android/externcalls/sdk/signaling/SignalingProvider;", "Lru/ok/android/externcalls/sdk/sessionroom/internal/participant/SessionRoomParticipantsDataProviderImpl;", "calls-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class SessionRoomAdminCommandExecutorImpl extends SessionRoomCommandExecutorBase implements SessionRoomAdminCommandExecutor {
    private final SessionRoomParticipantsDataProviderImpl participantDataProvider;
    private final SignalingProvider signalingProvider;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lge1;", "Lru/ok/android/externcalls/sdk/id/InternalId;", "id", "Ljue;", "invoke", "(Lge1;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutorImpl$moveParticipant$1, reason: invalid class name */
    public static final class AnonymousClass1 extends b97 implements u16 {
        final /* synthetic */ u16 $onError;
        final /* synthetic */ s16 $onSuccess;
        final /* synthetic */ MoveParticipantParams $params;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MoveParticipantParams moveParticipantParams, s16 s16Var, u16 u16Var) {
            super(1);
            this.$params = moveParticipantParams;
            this.$onSuccess = s16Var;
            this.$onError = u16Var;
        }

        @Override // defpackage.u16
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ge1) obj);
            return jue.a;
        }

        public final void invoke(ge1 ge1Var) {
            SessionRoomAdminCommandExecutorImpl sessionRoomAdminCommandExecutorImpl = SessionRoomAdminCommandExecutorImpl.this;
            w2d toRoomId = this.$params.getToRoomId();
            if (toRoomId == null) {
                throw new IllegalArgumentException("Session room id is required".toString());
            }
            sessionRoomAdminCommandExecutorImpl.switchRoom(new g7e(ge1Var, toRoomId), this.$onSuccess, this.$onError);
        }
    }

    public SessionRoomAdminCommandExecutorImpl(SignalingProvider signalingProvider, SessionRoomParticipantsDataProviderImpl sessionRoomParticipantsDataProviderImpl) {
        this.signalingProvider = signalingProvider;
        this.participantDataProvider = sessionRoomParticipantsDataProviderImpl;
    }

    private static final void activateRooms$lambda$0(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    private final rve buildUpdateRoomsParams(Map<v2d, ? extends List<ParticipantId>> addToRooms, Map<v2d, ? extends List<ParticipantId>> removeFromRooms, Map<ParticipantId, ge1> externalToInternalIdsMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashSet<v2d> linkedHashSet = new LinkedHashSet();
        for (Map.Entry<v2d, ? extends List<ParticipantId>> entry : addToRooms.entrySet()) {
            linkedHashSet.add(entry.getKey());
            Iterator<ParticipantId> it = entry.getValue().iterator();
            while (it.hasNext()) {
                ge1 ge1Var = externalToInternalIdsMap.get(it.next());
                if (ge1Var != null) {
                    v2d key = entry.getKey();
                    Object arrayList = linkedHashMap.get(key);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(key, arrayList);
                    }
                    ((List) arrayList).add(ge1Var);
                }
            }
        }
        for (Map.Entry<v2d, ? extends List<ParticipantId>> entry2 : removeFromRooms.entrySet()) {
            linkedHashSet.add(entry2.getKey());
            Iterator<ParticipantId> it2 = entry2.getValue().iterator();
            while (it2.hasNext()) {
                ge1 ge1Var2 = externalToInternalIdsMap.get(it2.next());
                if (ge1Var2 != null) {
                    v2d key2 = entry2.getKey();
                    Object arrayList2 = linkedHashMap2.get(key2);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap2.put(key2, arrayList2);
                    }
                    ((List) arrayList2).add(ge1Var2);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(q23.H(linkedHashSet, 10));
        for (v2d v2dVar : linkedHashSet) {
            pve pveVar = new pve();
            pveVar.a = v2dVar;
            List list = (List) linkedHashMap.get(v2dVar);
            if (list != null) {
                pveVar.b = list;
            }
            List list2 = (List) linkedHashMap2.get(v2dVar);
            if (list2 != null) {
                pveVar.c = list2;
            }
            arrayList4.add(pveVar);
        }
        arrayList3.clear();
        arrayList3.addAll(arrayList4);
        ArrayList arrayList5 = new ArrayList(q23.H(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            pve pveVar2 = (pve) it3.next();
            arrayList5.add(new qve(pveVar2.a, (List) pveVar2.b, (List) pveVar2.c));
        }
        return new rve(arrayList5);
    }

    private static final void removeRooms$lambda$2(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void switchRoom$lambda$4(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateRooms$lambda$6(s16 s16Var, JSONObject jSONObject) {
        if (s16Var != null) {
            s16Var.invoke();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor
    public void activateRooms(r7 params, s16 onSuccess, u16 onError) {
        throw null;
    }

    @Override // ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor
    public void assignParticipantsToRooms(AssignParticipantsToRoomsParams params, s16 onSuccess, u16 onError) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.addAll(q23.I(params.getAddParticipantsToRoomsMap().values()));
            linkedHashSet.addAll(q23.I(params.getRemoveParticipantsFromRoomsMap().values()));
            updateRooms(buildUpdateRoomsParams(params.getAddParticipantsToRoomsMap(), params.getRemoveParticipantsFromRoomsMap(), this.participantDataProvider.getInternalIdsByExternal(linkedHashSet)), onSuccess, onError);
        } catch (Throwable th) {
            if (onError != null) {
                onError.invoke(th);
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor
    public void moveParticipant(MoveParticipantParams params, s16 onSuccess, u16 onError) {
        ParticipantId participantId = params.getParticipantId();
        if (participantId != null) {
            this.participantDataProvider.resolveInternalIdByExternal(participantId, new AnonymousClass1(params, onSuccess, onError), onError);
            return;
        }
        w2d toRoomId = params.getToRoomId();
        if (toRoomId == null) {
            throw new IllegalArgumentException("Session room id is required".toString());
        }
        switchRoom(new g7e(null, toRoomId), onSuccess, onError);
    }

    @Override // ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor
    public void removeRooms(f9c params, s16 onSuccess, u16 onError) {
        throw null;
    }

    @Override // ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor
    public void switchRoom(g7e params, s16 onSuccess, u16 onError) {
        mfd mfdVar = SignalingProviderKt.get(this.signalingProvider, onError);
        if (mfdVar == null) {
            return;
        }
        mfdVar.d(x87.C(params), false, new ps(10, onSuccess), new r2d(this, onError, 0));
    }

    @Override // ru.ok.android.externcalls.sdk.sessionroom.internal.command.SessionRoomAdminCommandExecutor
    public void updateRooms(rve params, s16 onSuccess, u16 onError) throws JSONException {
        x66 x66Var;
        mfd mfdVar = SignalingProviderKt.get(this.signalingProvider, onError);
        if (mfdVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "update-rooms");
        Collection<qve> collection = params.a;
        if (collection == null) {
            x66Var = new x66(jSONObject);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (qve qveVar : collection) {
                JSONObject jSONObject2 = new JSONObject();
                v2d v2dVar = qveVar.a;
                if (v2dVar != null) {
                    jSONObject2.put("id", v2dVar.a);
                }
                Collection collection2 = qveVar.b;
                if (collection2 != null) {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        jSONArray2.put(((ge1) it.next()).c());
                    }
                    jSONObject2.put("addParticipantIds", jSONArray2);
                }
                Collection collection3 = qveVar.c;
                if (collection3 != null) {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        jSONArray3.put(((ge1) it2.next()).c());
                    }
                    jSONObject2.put("removeParticipantIds", jSONArray3);
                }
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("rooms", jSONArray);
            x66Var = new x66(jSONObject);
        }
        mfdVar.d(x66Var, false, new ps(11, onSuccess), new r2d(this, onError, 1));
    }
}
