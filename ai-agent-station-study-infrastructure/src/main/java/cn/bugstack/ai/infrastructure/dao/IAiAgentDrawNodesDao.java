package cn.bugstack.ai.infrastructure.dao;

import cn.bugstack.ai.infrastructure.dao.po.AiAgentDrawNodes;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * AI智能体拖拉拽配置节点表 DAO
 * @author bugstack虫洞栈
 * @description AI智能体拖拉拽配置节点表数据访问对象
 */
@Mapper
public interface IAiAgentDrawNodesDao {

    /**
     * 插入节点配置
     * @param aiAgentDrawNodes 节点配置对象
     * @return 影响行数
     */
    int insert(AiAgentDrawNodes aiAgentDrawNodes);

    /**
     * 批量插入节点配置
     * @param nodesList 节点配置列表
     * @return 影响行数
     */
    int batchInsert(List<AiAgentDrawNodes> nodesList);

    /**
     * 根据ID更新节点配置
     * @param aiAgentDrawNodes 节点配置对象
     * @return 影响行数
     */
    int updateById(AiAgentDrawNodes aiAgentDrawNodes);

    /**
     * 根据配置ID和节点ID更新节点配置
     * @param aiAgentDrawNodes 节点配置对象
     * @return 影响行数
     */
    int updateByConfigIdAndNodeId(AiAgentDrawNodes aiAgentDrawNodes);

    /**
     * 根据ID删除节点配置
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 根据配置ID删除所有节点配置
     * @param configId 配置ID
     * @return 影响行数
     */
    int deleteByConfigId(String configId);

    /**
     * 根据配置ID和节点ID删除节点配置
     * @param configId 配置ID
     * @param nodeId 节点ID
     * @return 影响行数
     */
    int deleteByConfigIdAndNodeId(String configId, String nodeId);

    /**
     * 根据ID查询节点配置
     * @param id 主键ID
     * @return 节点配置对象
     */
    AiAgentDrawNodes queryById(Long id);

    /**
     * 根据配置ID和节点ID查询节点配置
     * @param configId 配置ID
     * @param nodeId 节点ID
     * @return 节点配置对象
     */
    AiAgentDrawNodes queryByConfigIdAndNodeId(String configId, String nodeId);

    /**
     * 根据配置ID查询所有节点配置
     * @param configId 配置ID
     * @return 节点配置列表
     */
    List<AiAgentDrawNodes> queryByConfigId(String configId);

    /**
     * 根据节点类型查询节点配置
     * @param nodeType 节点类型
     * @return 节点配置列表
     */
    List<AiAgentDrawNodes> queryByNodeType(String nodeType);

    /**
     * 根据引用ID查询节点配置
     * @param refId 引用ID
     * @return 节点配置列表
     */
    List<AiAgentDrawNodes> queryByRefId(String refId);

}