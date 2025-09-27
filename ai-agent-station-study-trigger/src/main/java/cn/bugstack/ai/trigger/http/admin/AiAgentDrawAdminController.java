package cn.bugstack.ai.trigger.http.admin;

import cn.bugstack.ai.infrastructure.dao.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 拖拉拽
 *
 * @author xiaofuge bugstack.cn @小傅哥
 * 2025/9/28 07:35
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/admin/ai-agent-draw")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class AiAgentDrawAdminController {

    @Resource
    private IAiAgentDrawConfigDao aiAgentDrawConfigDao;
    @Resource
    private IAiAgentDrawEdgesDao aiAgentDrawEdgesDao;
    @Resource
    private IAiAgentDrawHistoryDao aiAgentDrawHistoryDao;
    @Resource
    private IAiAgentDrawNodesDao aiAgentDrawNodesDao;
    @Resource
    private IAiAgentDrawRelationsDao aiAgentDrawRelationsDao;



}
