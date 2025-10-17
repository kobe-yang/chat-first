package com.fox.chat.first.server.api.controller;

import com.fox.chat.first.server.api.dto.ApiResponse;
import com.fox.chat.first.server.api.dto.FriendView;
import com.fox.chat.first.server.service.FriendService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/friend")
public class FriendController {

    private final FriendService friendService;

    public FriendController(FriendService friendService) {
        this.friendService = friendService;
    }

    @GetMapping("/list")
    public ApiResponse<List<FriendView>> getFriends(@RequestParam("userId") Long userId) {
        return ApiResponse.ok(friendService.getFriends(userId));
    }

    @GetMapping("/pending")
    public ApiResponse<List<FriendView>> getPendingRequests(@RequestParam("userId") Long userId) {
        return ApiResponse.ok(friendService.getPendingRequests(userId));
    }

    @PostMapping("/request")
    public ApiResponse<Boolean> sendFriendRequest(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        Long friendId = Long.valueOf(body.get("friendId").toString());
        String remark = body.get("remark") != null ? body.get("remark").toString() : null;
        
        boolean success = friendService.sendFriendRequest(userId, friendId, remark);
        return success ? ApiResponse.ok(true) : ApiResponse.fail("发送好友请求失败");
    }

    @PostMapping("/accept")
    public ApiResponse<Boolean> acceptFriendRequest(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        Long friendId = Long.valueOf(body.get("friendId").toString());
        
        boolean success = friendService.acceptFriendRequest(userId, friendId);
        return success ? ApiResponse.ok(true) : ApiResponse.fail("接受好友请求失败");
    }

    @PostMapping("/reject")
    public ApiResponse<Boolean> rejectFriendRequest(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        Long friendId = Long.valueOf(body.get("friendId").toString());
        
        boolean success = friendService.rejectFriendRequest(userId, friendId);
        return success ? ApiResponse.ok(true) : ApiResponse.fail("拒绝好友请求失败");
    }

    @DeleteMapping("/delete")
    public ApiResponse<Boolean> deleteFriend(@RequestParam("userId") Long userId, @RequestParam("friendId") Long friendId) {
        boolean success = friendService.deleteFriend(userId, friendId);
        return success ? ApiResponse.ok(true) : ApiResponse.fail("删除好友失败");
    }

    @PutMapping("/remark")
    public ApiResponse<Boolean> updateRemark(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        Long friendId = Long.valueOf(body.get("friendId").toString());
        String remark = body.get("remark") != null ? body.get("remark").toString() : null;
        
        boolean success = friendService.updateRemark(userId, friendId, remark);
        return success ? ApiResponse.ok(true) : ApiResponse.fail("更新备注失败");
    }
}