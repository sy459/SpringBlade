package org.springblade.sypay.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springblade.entity.Blog;
import org.springblade.sypay.mapper.BlogMapper;
import org.springblade.sypay.service.IBlogService;
import org.springframework.stereotype.Service;

@Service
public class BlogServiceImpl extends ServiceImpl<BlogMapper, Blog> implements IBlogService {
}
